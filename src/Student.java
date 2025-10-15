public class Student {
    private int id;
    private String jmeno;
    private double studijniPrumer;

    public Student(int id, String jmeno, double studijniPrumer) throws InvalidAvarageExeption {
        this.id = id;
        this.jmeno = jmeno;

        if(studijniPrumer < 1 || studijniPrumer > 5){
            throw new InvalidAvarageExeption("studijniPrumer must be between 1 and 5");
        }
        else this.studijniPrumer = studijniPrumer;
    }

    public int getId() {
        return id;
    }

    public String getJmeno() {
        return jmeno;
    }

    public double getStudijniPrumer(){
        return studijniPrumer;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setJmeno(String jmeno) {
        this.jmeno = jmeno;
    }

    public void setStudijniPrumer(double studijniPrumer){
        this.studijniPrumer = studijniPrumer;
    }

    @Override
    public String toString() {
        return "Student: "+id+", jmeno: "+jmeno+", prumer: "+studijniPrumer;
    }
}
