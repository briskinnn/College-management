package daniel_dzyuba_ron_briskin;

import java.io.Serializable;

public class DoctorLecturer extends Lecturer implements Serializable {
    private static final long serialVersionUID = 1L;
    private String[] articles;
    private int numArticles;

    public DoctorLecturer(String lecturer_Name, String id, Title title, String degree_Name, Boolean lecturers_Department, String department_Name, int salary) {
        super(lecturer_Name, id, title, degree_Name, lecturers_Department, department_Name, salary);
        this.articles = new String[10];  // Initial size of 10
        this.numArticles = 0;
    }

    public void addArticle(String article) {
        if (numArticles == articles.length) {
            // Double array size
            String[] newArticles = new String[articles.length * 2];
            for (int i = 0; i < articles.length; i++) {
                newArticles[i] = articles[i];
            }
            articles = newArticles;
        }
        articles[numArticles++] = article;
    }

    public int getNumArticles() {
        return numArticles;
    }

    public String[] getArticles() {
        String[] result = new String[numArticles];
        for (int i = 0; i < numArticles; i++) {
            result[i] = articles[i];
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.delete(sb.length() - 1, sb.length());  // Remove the last '}'
        sb.append(", articles=[");
        for (int i = 0; i < numArticles; i++) {
            if (i > 0) sb.append(", ");
            sb.append('\'').append(articles[i]).append('\'');
        }
        sb.append("]}");
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (!(obj instanceof DoctorLecturer)) return false;
        DoctorLecturer other = (DoctorLecturer) obj;
        if (numArticles != other.numArticles) return false;
        for (int i = 0; i < numArticles; i++) {
            if (!articles[i].equals(other.articles[i])) return false;
        }
        return true;
    }
} 