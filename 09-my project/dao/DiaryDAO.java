package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

import common.DBConnection;
import dto.DiaryDTO;

// DBConnection 이 다른 패키지에 있으면 그 패키지를 import 하세요
public class DiaryDAO {

    /**
     * 일기 저장 (점수·위로글은 AI 분석 후 따로 UPDATE)
     * @return 1 성공 / -1 같은 날짜 일기가 이미 있음(ORA-00001) / 0 실패
     */
    public int insert(DiaryDTO d) {
        String sql = "insert into " + Tables.DIARY
                   + " (friend_code, diary_date, title, content, mood, open_yn) values (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, d.getFriendCode());
            ps.setDate(2, new java.sql.Date(d.getDiaryDate().getTime()));
            ps.setString(3, d.getTitle());
            ps.setString(4, d.getContent());      // CLOB 컬럼이지만 setString 으로 OK
            ps.setString(5, d.getMood());
            ps.setString(6, d.getOpenYn());
            int r = ps.executeUpdate();
            if (!con.getAutoCommit()) {
                con.commit();
            }
            return r;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1) {          // ORA-00001: PK(친구코드, 일기날짜) 중복
                return -1;
            }
            e.printStackTrace();
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /** AI 분석 결과 저장 (감정점수 = 긍정 %, 위로글) */
    public int updateAnalysis(String friendCode, Date diaryDate, int score, String comfort) {
        String sql = "update " + Tables.DIARY + " set score = ?, comfort = ? where friend_code = ? and diary_date = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, score);
            ps.setString(2, comfort);
            ps.setString(3, friendCode);
            ps.setDate(4, new java.sql.Date(diaryDate.getTime()));
            int r = ps.executeUpdate();
            if (!con.getAutoCommit()) {
                con.commit();
            }
            return r;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /**
     * 일기 한 편 조회 (권한 확인 포함)
     * 내 일기이거나, (공개 Y 이고 + 보는 사람이 친구 관계)일 때만 조회됨. 아니면 null
     */
    public DiaryDTO selectOne(String ownerCode, Date diaryDate, String viewerCode) {
        String sql = "select d.friend_code, d.diary_date, d.title, d.content, d.mood, d.score, d.comfort,"
                   + "       d.update_date, d.open_yn, m.name"
                   + "  from " + Tables.DIARY + " d join " + Tables.MEMBER + " m on m.friend_code = d.friend_code"
                   + " where d.friend_code = ? and d.diary_date = ?"
                   + "   and (d.friend_code = ?"
                   + "        or (d.open_yn = 'Y' and exists (select 1 from " + Tables.FRIEND + " f"
                   + "                                        where f.my_code = ? and f.friend_code = d.friend_code)))";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ownerCode);
            ps.setDate(2, new java.sql.Date(diaryDate.getTime()));
            ps.setString(3, viewerCode);
            ps.setString(4, viewerCode);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    DiaryDTO d = new DiaryDTO();
                    d.setFriendCode(rs.getString("friend_code"));
                    d.setDiaryDate(rs.getDate("diary_date"));
                    d.setTitle(rs.getString("title"));
                    d.setContent(rs.getString("content"));
                    d.setMood(rs.getString("mood"));
                    int score = rs.getInt("score");
                    d.setScore(rs.wasNull() ? null : score);     // NULL 이면 분석 전
                    d.setComfort(rs.getString("comfort"));
                    d.setUpdateDate(rs.getDate("update_date"));
                    d.setOpenYn(rs.getString("open_yn"));
                    d.setWriterName(rs.getString("name"));
                    return d;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

	public DiaryDTO getView(String friendcode, String date) {
		String sql = "select *\r\n"
				+ "from my_권구봉_diary\r\n"
				+ "where friend_code = ?\r\n"
				+ "and diary_date = ?";
		
        try (
        		Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
               ps.setString(1, friendcode);
               ps.setDate(2, java.sql.Date.valueOf(date));
               try (ResultSet rs = ps.executeQuery()) {
                   if (rs.next()) {
                       DiaryDTO d = new DiaryDTO();
                       d.setFriendCode(rs.getString("friend_code"));
                       d.setDiaryDate(rs.getDate("diary_date"));
                       d.setTitle(rs.getString("title"));
                       d.setContent(rs.getString("content"));
                       d.setMood(rs.getString("mood"));
                       int score = rs.getInt("score");
                       d.setScore(rs.wasNull() ? null : score);     // NULL 이면 분석 전
                       d.setComfort(rs.getString("comfort"));
                       d.setUpdateDate(rs.getDate("update_date"));
                       d.setOpenYn(rs.getString("open_yn"));
                       return d;
                   }
               }
           } catch (Exception e) {
               e.printStackTrace();
           }
           return null;
       }
/*	//전체조회
	public ArrayList<DiaryDTO> getDiary(String friendCode) {
		ArrayList<DiaryDTO> arr = new ArrayList<DiaryDTO>();
		String sql = "select *\r\n"
				+ "from my_권구봉_diary\r\n"
				+ "where friend_code = ?\r\n"
				+ "order by diary_date desc";
		try {
			Connection con = DBConnection.getConnection();
			LogPreparedStatement ps = new LogPreparedStatement(con, sql);
			ps.setString(1, friendCode);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
                DiaryDTO d = new DiaryDTO();
                d.setFriendCode(rs.getString("friend_code"));
                d.setDiaryDate(rs.getDate("diary_date"));
                d.setTitle(rs.getString("title"));
                d.setContent(rs.getString("content"));
                d.setMood(rs.getString("mood"));
                int score = rs.getInt("score");
                d.setScore(rs.wasNull() ? null : score);     // NULL 이면 분석 전
                d.setComfort(rs.getString("comfort"));
                d.setUpdateDate(rs.getDate("update_date"));
                d.setOpenYn(rs.getString("open_yn"));
				arr.add(d);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			
		}
		return arr;
	}
*/
	
	
	public ArrayList<DiaryDTO> getDiarySearch(String friendCode, String search) {
		ArrayList<DiaryDTO> arr = new ArrayList<DiaryDTO>();
		String sql = "select *\r\n"
				+ "from(\r\n"
				+ "    select a.*,rownum as rn\r\n"
				+ "    from(\r\n"
				+ "        SELECT *\r\n"
				+ "        FROM my_권구봉_diary\r\n"
				+ "        WHERE friend_code = ?\r\n"
				+ "        and (title LIKE '%' || ? || '%'\r\n"
				+ "           OR content LIKE '%' || ? || '%')\r\n"
				+ "        ORDER BY diary_date\r\n"
				+ "        ) a\r\n"
				+ "    where rownum<=9\r\n"
				+ "    )\r\n"
				+ "where rn>=1\r\n"
				+ "order by rn desc\r\n"
				+ "";
/*		String sql = "SELECT *\r\n"
				+ "FROM my_권구봉_diary\r\n"
				+ "WHERE friend_code = ?\r\n"
				+ "and (title LIKE '%' || ? || '%'\r\n"
				+ "   OR content LIKE '%' || ? || '%')\r\n"
				+ "ORDER BY diary_date DESC";
*/
		try {
			Connection con = DBConnection.getConnection();
			LogPreparedStatement ps = new LogPreparedStatement(con, sql);
			ps.setString(1, friendCode);
			ps.setString(2, search);
			ps.setString(3, search);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
                DiaryDTO d = new DiaryDTO();
                d.setFriendCode(rs.getString("friend_code"));
                d.setDiaryDate(rs.getDate("diary_date"));
                d.setTitle(rs.getString("title"));
                d.setContent(rs.getString("content"));
                d.setMood(rs.getString("mood"));
                int score = rs.getInt("score");
                d.setScore(rs.wasNull() ? null : score);     // NULL 이면 분석 전
                d.setComfort(rs.getString("comfort"));
                d.setUpdateDate(rs.getDate("update_date"));
                d.setOpenYn(rs.getString("open_yn"));
                d.setRn(rs.getInt("rn"));
				arr.add(d);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return arr;
	}

	
	
	
	
	
	

    // ===================================================================
    //  일기 목록 (거르는 건 자바에서 하니까, DAO 는 "가져오기"만 한다)
    // ===================================================================

    /** 내 일기 전부 (오래된 순) */
    public ArrayList<DiaryDTO> getDiary(String friendCode) {
        ArrayList<DiaryDTO> arr = new ArrayList<DiaryDTO>();
        String sql = "select * from " + Tables.DIARY + " where friend_code = ? order by diary_date asc";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, friendCode);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    arr.add(mapRow(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arr;
    }

    /**
     * 친구의 일기 (오래된 순)
     * 공개(Y)로 해둔 것만, 그리고 보는 사람(viewerCode)과 친구 관계일 때만 가져온다. 아니면 빈 목록
     */
    public ArrayList<DiaryDTO> getFriendDiary(String ownerCode, String viewerCode) {
        ArrayList<DiaryDTO> arr = new ArrayList<DiaryDTO>();
        String sql = "select d.* from " + Tables.DIARY + " d"
                   + " where d.friend_code = ?"
                   + "   and d.open_yn = 'Y'"
                   + "   and exists (select 1 from " + Tables.FRIEND + " f"
                   + "                where f.my_code = ? and f.friend_code = d.friend_code)"
                   + " order by d.diary_date asc";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, ownerCode);
            ps.setString(2, viewerCode);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    arr.add(mapRow(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arr;
    }

    /** ResultSet 한 줄 → DiaryDTO */
    private DiaryDTO mapRow(ResultSet rs) throws SQLException {
        DiaryDTO d = new DiaryDTO();
        d.setFriendCode(rs.getString("friend_code"));
        d.setDiaryDate(rs.getDate("diary_date"));
        d.setTitle(rs.getString("title"));
        d.setContent(rs.getString("content"));
        d.setMood(rs.getString("mood"));
        int score = rs.getInt("score");
        d.setScore(rs.wasNull() ? null : score);     // NULL 이면 분석 전
        d.setComfort(rs.getString("comfort"));
        d.setUpdateDate(rs.getDate("update_date"));
        d.setOpenYn(rs.getString("open_yn"));
        return d;
    }
    
    
    ///일기 이미 있으면 수정저장.
	public int update(DiaryDTO d) {
		 String sql = "update my_권구봉_diary\r\n"
		 		+ "set title= ?, \r\n"
		 		+ "    content= ?, \r\n"
		 		+ "    mood= ?, \r\n"
		 		+ "    open_yn= ?\r\n"
		 		+ "where friend_code= ?\r\n"
		 		+ "and diary_date = ?";
      try (Connection con = DBConnection.getConnection();
           PreparedStatement ps = con.prepareStatement(sql)) {
          ps.setString(5, d.getFriendCode());
          ps.setDate(6, new java.sql.Date(d.getDiaryDate().getTime()));
          ps.setString(1, d.getTitle());
          ps.setString(2, d.getContent());      // CLOB 컬럼이지만 setString 으로 OK
          ps.setString(3, d.getMood());
          ps.setString(4, d.getOpenYn());
          int r = ps.executeUpdate();
          if (!con.getAutoCommit()) {
              con.commit();
          }
          return r;
      } catch (SQLException e) {
          e.printStackTrace();
          return 0;
      } catch (Exception e) {
          e.printStackTrace();
          return 0;
      }
  }
	
	
	
	
	
	
	
	
}
