import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

class ToDo{
    private String Title;
    private boolean Done;

    public ToDo(String Title){
        this.Title = Title;
        this.Done = false;
    }

    public ToDo(String Title, boolean Done){
        this.Title = Title;
        this.Done = Done;
    }

    public boolean isDone(){
        return Done;
    }

    public String getTitle(){
        return Title;
    }

    public String getInfo(){
        if(Done){
            return "[x]" + " " + Title;
        }
        
        return "[ ]" + " " + Title;
    }

    public String getData(){
        return Title + "," + Done;
    }

    public void setDone(){
        Done = true;
    }
}

class ToDoList{
    private ArrayList<ToDo> list;

    public ToDoList(){
        list = new ArrayList<>();
    }

    public void print_list(){
        System.out.println("Printing List...");
        if(!list.isEmpty()){
            for(ToDo t : list){
                System.out.println(t.getInfo());
            }

            return;
        }
        System.out.println("- Error: List is Empty.");
    }

    public void add(String title){
        list.add(new ToDo(title));
    }

    public void set_done(int index){
        list.get(index).setDone();
    }

    public void save(){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("save_data.txt"))){
            for(ToDo t : list){
                bw.write(t.getData() + "\n");
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public boolean load(){
        try(BufferedReader br = new BufferedReader(new FileReader("save_data.txt"))){
            while(true){
                String line = br.readLine();

                if(line != null){
                    String[] line_data = line.split(",");
                    String title = line_data[0];
                    boolean done = line_data[1].equals("true") ? true : false;

                    list.add(new ToDo(title, done));
                }
                else{
                    break;
                }
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return false;
        }

        return true;
    }
}

public class ToDoApp {
    public static void main(String[] args) {
        ToDoList list = new ToDoList();
        
        list.load();

        list.print_list();

        list.save();
    }    
}
