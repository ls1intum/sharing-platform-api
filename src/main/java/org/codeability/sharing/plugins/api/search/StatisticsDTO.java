package org.codeability.sharing.plugins.api.search;

import java.io.Serializable;

/**
 * A DTO for the statistics entity.
 */
public class StatisticsDTO implements Serializable {

    /**
	 * serialVersionUID
	 */
    private static final long serialVersionUID = 1L;

    private Long id;

    private Integer views;

    private Integer downloads;

    private String exerciseID;

    Boolean badgeRewarded;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getViews() {
        return views;
    }

    public void setViews(Integer views) {
        this.views = views;
    }

    public Integer getDownloads() {
        return downloads;
    }

    public void setDownloads(Integer downloads) {
        this.downloads = downloads;
    }

    public String getExerciseID() {
        return exerciseID;
    }

    public void setExerciseID(String exerciseID) {
        this.exerciseID = exerciseID;
    }

    public Boolean getBadgeRewarded() {
        return badgeRewarded;
    }

    public void setBadgeRewarded(Boolean badgeRewarded) {
        this.badgeRewarded = badgeRewarded;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof StatisticsDTO)) {
            return false;
        }

        return id != null && id.equals(((StatisticsDTO) o).id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "StatisticsDTO{" +
                "id=" + getId() +
                ", views=" + getViews() +
                ", downloads=" + getDownloads() +
                ", exerciseID=" + getExerciseID() +
                "}";
    }

}
