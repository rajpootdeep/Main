package org.collectionFramework.Queue;




public class StudentMarks implements Comparable<StudentMarks>{

    private int mathMarks;
    private int scienceMarks;

        public StudentMarks() {
            this.mathMarks = (int) (Math.random() * 100);
            this.scienceMarks = (int) (Math.random() * 100);
        }

    @Override
    public int compareTo(StudentMarks o) {
            if(this.mathMarks == o.mathMarks)
                return this.scienceMarks - o.scienceMarks;
        return this.mathMarks - o.mathMarks;
    }
    @Override
    public String toString(){
            return this.mathMarks + " " + this.scienceMarks;
    }

    public int getScienceMarks() {
        return scienceMarks;
    }

    public void setScienceMarks(int scienceMarks) {
        this.scienceMarks = scienceMarks;
    }

    public int getMathMarks() {
        return mathMarks;
    }

    public void setMathMarks(int mathMarks) {
        this.mathMarks = mathMarks;
    }
}
