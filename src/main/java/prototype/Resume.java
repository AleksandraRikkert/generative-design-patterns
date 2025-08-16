package prototype;

import java.util.ArrayList;
import java.util.List;

public class Resume {

    private String name;
    private String position;
    private List<String> skills;

    public Resume(String name, String position, List<String> skills) {
        this.name = name;
        this.position = position;
        this.skills = skills;
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private Resume(String name, String position, Resume resume) {
        this.name = name;
        this.position = position;
        this.skills = new ArrayList<>(resume.skills);
    }

    public Resume clone(String name, String position) {

        return new Resume(name, position, this);
    }
}
