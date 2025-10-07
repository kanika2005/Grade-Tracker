package com.example.gradetracker.model;

public class Marks {
    private Integer os;
    private Integer dsa;
    private Integer javaMarks;
    private Integer cpp;
    private Integer python;
    private Integer cn;
    private Integer maths;
    private Integer oose;
    private Integer aptitude;
    private Integer systemDesign;

    public Marks() {}

    public Marks(int os, int dsa, int javaMarks, int cpp, int python, int cn, int maths, int oose, int aptitude, int systemDesign) {
        this.os = os; this.dsa = dsa; this.javaMarks = javaMarks; this.cpp = cpp; this.python = python; this.cn = cn;
        this.maths = maths; this.oose = oose; this.aptitude = aptitude; this.systemDesign = systemDesign;
    }

    // getters & setters
    public Integer getOs() { return os; }
    public void setOs(Integer os) { this.os = os; }
    public Integer getDsa() { return dsa; }
    public void setDsa(Integer dsa) { this.dsa = dsa; }
    public Integer getJavaMarks() { return javaMarks; }
    public void setJavaMarks(Integer javaMarks) { this.javaMarks = javaMarks; }
    public Integer getCpp() { return cpp; }
    public void setCpp(Integer cpp) { this.cpp = cpp; }
    public Integer getPython() { return python; }
    public void setPython(Integer python) { this.python = python; }
    public Integer getCn() { return cn; }
    public void setCn(Integer cn) { this.cn = cn; }
    public Integer getMaths() { return maths; }
    public void setMaths(Integer maths) { this.maths = maths; }
    public Integer getOose() { return oose; }
    public void setOose(Integer oose) { this.oose = oose; }
    public Integer getAptitude() { return aptitude; }
    public void setAptitude(Integer aptitude) { this.aptitude = aptitude; }
    public Integer getSystemDesign() { return systemDesign; }
    public void setSystemDesign(Integer systemDesign) { this.systemDesign = systemDesign; }
}
