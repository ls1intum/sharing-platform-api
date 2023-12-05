package org.codeability.sharing.plugins.api.search;

public class SearchOrdering {

    private double factorBadge;
    private double factorDownloads;
    private double factorViews;
    public SearchOrdering(double factorBadge, double factorDownloads, double factorViews) {
        this.factorBadge = factorBadge;
        this.factorDownloads = factorDownloads;
        this.factorViews = factorViews;
    }

    // needed for serialization
    public SearchOrdering() {

    }

    public static SearchOrdering getDefault() {
        return new SearchOrdering(100, 10, 1);
    }

    public double getFactorBadge() {
        return factorBadge;
    }

    public double getFactorDownloads() {
        return factorDownloads;
    }

    public double getFactorViews() {
        return factorViews;
    }

    public void setFactorBadge(double factorBadge) {
        this.factorBadge = factorBadge;
    }

    public void setFactorDownloads(double factorDownloads) {
        this.factorDownloads = factorDownloads;
    }

    public void setFactorViews(double factorViews) {
        this.factorViews = factorViews;
    }
}
