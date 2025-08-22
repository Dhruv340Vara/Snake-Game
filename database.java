import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

class database{
    private Connection con;
    private Statement stm;
    
	database(){
        try{
            Class.forName("org.sqlite.JDBC");
            con=DriverManager.getConnection("jdbc:sqlite:snake.db");
            stm=con.createStatement();
			createDatabase();
		}catch(ClassNotFoundException e){
			System.out.println(e);
		}catch(SQLException e){
            System.out.println(e);
        }
    }
	
	void createDatabase(){
        try{
            String sql="create table if not exists score(id integer primary key autoincrement, score integer default 0);";
            stm.execute(sql);
        }catch(SQLException e){
            System.out.println(e);
        }
	}
	
    void setdata(int score){
        try{
            stm.executeUpdate("insert into score values(null, "+score+")");

        }catch(Exception e){
            System.out.println(e);
        }
    }
    int[] getdata(){
        int[] a=new int[2];
        try{
            ResultSet Lastscore=stm.executeQuery("SELECT score FROM score ORDER BY id DESC LIMIT 1");
            Lastscore.next();
            a[0]=Lastscore.getInt("score");
            ResultSet Bastscore=stm.executeQuery("SELECT max(score) FROM score");
            Bastscore.next();
            a[1]=Bastscore.getInt(1);
        }catch(Exception e){
            System.out.println(e);
        }
        return a;
    }
}