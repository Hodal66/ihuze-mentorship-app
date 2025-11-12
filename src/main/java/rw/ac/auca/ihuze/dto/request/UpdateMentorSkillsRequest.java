package rw.ac.auca.ihuze.dto.request;

import java.util.Set;

public class UpdateMentorSkillsRequest {
    private Set<Long> skillIds;

    public Set<Long> getSkillIds() { return skillIds; }
    public void setSkillIds(Set<Long> skillIds) { this.skillIds = skillIds; }
}