package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import common.DBConnection;

public class FriendsDao {
	
	Connection con = null;
	LoggableStatement ps =null;
	ResultSet rs = null;
	
	
	
	// 쿼리1: 친구 목록 (코드, 이름, 친구된 날짜)
	public ArrayList<FriendDTO> getFriendList(String myCode) {
	    ArrayList<FriendDTO> arr = new ArrayList<FriendDTO>();
	    String sql = "select m.friend_code, m.name, f.reg_date "
	               + "from my_권구봉_friend f join my_권구봉_member m on m.friend_code = f.friend_code "
	               + "where f.my_code = ? and m.delete_date is null order by f.reg_date desc";
	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, myCode);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {                       // 친구 한 명 = 한 줄
	                FriendDTO f = new FriendDTO();
	                f.setFriendCode(rs.getString("friend_code"));
	                f.setName(rs.getString("name"));
	                f.setRegDate(rs.getDate("reg_date"));
	                arr.add(f);
	            }
	        }
	    } catch (Exception e) { e.printStackTrace(); }
	    return arr;
	}

	// 쿼리2: 친구별 공개 일기 수 + 마지막 공개 날짜 (GROUP BY 라서 친구 한 명 = 한 줄)
	public ArrayList<FriendDTO> getFriendOpenInfo(String myCode) {
	    ArrayList<FriendDTO> arr = new ArrayList<FriendDTO>();
	    String sql = "select d.friend_code, count(*) as open_cnt, max(d.diary_date) as last_date "
	               + "from my_권구봉_diary d where d.open_yn = 'Y' "
	               + "and d.friend_code in (select friend_code from my_권구봉_friend where my_code = ?) "
	               + "group by d.friend_code";
	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {
	        ps.setString(1, myCode);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                FriendDTO f = new FriendDTO();
	                f.setFriendCode(rs.getString("friend_code"));
	                f.setOpenCnt(rs.getInt("open_cnt"));
	                f.setLastDate(rs.getDate("last_date"));
	                arr.add(f);
	            }
	        }
	    } catch (Exception e) { e.printStackTrace(); }
	    return arr;
	}
	
	
	
	
	//친추, 서로 코드쌍방으로올라감.
	public int friendAdd(String myCode, String friendCode, String reg_date) {
		int result = 0;
		String sql = "insert all\r\n"
				+ "    into my_권구봉_friend (my_code,friend_code,reg_date) values (?,?,?)\r\n"
				+ "    into my_권구봉_friend (my_code,friend_code,reg_date) values (?,?,?)\r\n"
				+ "select * from DUAL";
		
		try {
			con = DBConnection.getConnection();
			ps = new LoggableStatement(con, sql);
			ps.setString(1, myCode);
			ps.setString(2, friendCode);
			ps.setString(3, reg_date);
			ps.setString(4, friendCode);
			ps.setString(5, myCode);
			ps.setString(6, reg_date);			
			result = ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConnection.closeDB(con, ps, rs);
		}
		return result;
	}


}
