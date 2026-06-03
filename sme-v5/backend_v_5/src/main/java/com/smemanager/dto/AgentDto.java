package com.smemanager.dto;

import java.util.List;

public class AgentDto {

    public static class Analysis {
        private String recommendation;
        private String headline;
        private String explanation;
        private String urgency;
        private List<String> positives;
        private List<String> warnings;
        private List<String> actions;
        private SmeAvailabilitySummary smePool;
        private int confidenceScore;

        public Analysis() {}

        public String                  getRecommendation()  { return recommendation; }
        public String                  getHeadline()        { return headline; }
        public String                  getExplanation()     { return explanation; }
        public String                  getUrgency()         { return urgency; }
        public List<String>            getPositives()       { return positives; }
        public List<String>            getWarnings()        { return warnings; }
        public List<String>            getActions()         { return actions; }
        public SmeAvailabilitySummary  getSmePool()         { return smePool; }
        public int                     getConfidenceScore() { return confidenceScore; }

        public void setRecommendation(String v)                { recommendation  = v; }
        public void setHeadline(String v)                      { headline        = v; }
        public void setExplanation(String v)                   { explanation     = v; }
        public void setUrgency(String v)                       { urgency         = v; }
        public void setPositives(List<String> v)               { positives       = v; }
        public void setWarnings(List<String> v)                { warnings        = v; }
        public void setActions(List<String> v)                 { actions         = v; }
        public void setSmePool(SmeAvailabilitySummary v)       { smePool         = v; }
        public void setConfidenceScore(int v)                  { confidenceScore = v; }
    }

    public static class SmeAvailabilitySummary {
        private int totalAvailable;
        private int totalBooked;
        private int totalPending;
        private int matchingSpecialty;
        private int matchingAndAvailable;
        private List<String> recommendedSmeNames;
        private List<String> conflictSmeNames;

        public SmeAvailabilitySummary() {}

        public int          getTotalAvailable()       { return totalAvailable; }
        public int          getTotalBooked()          { return totalBooked; }
        public int          getTotalPending()         { return totalPending; }
        public int          getMatchingSpecialty()    { return matchingSpecialty; }
        public int          getMatchingAndAvailable() { return matchingAndAvailable; }
        public List<String> getRecommendedSmeNames()  { return recommendedSmeNames; }
        public List<String> getConflictSmeNames()     { return conflictSmeNames; }

        public void setTotalAvailable(int v)                    { totalAvailable       = v; }
        public void setTotalBooked(int v)                       { totalBooked          = v; }
        public void setTotalPending(int v)                      { totalPending         = v; }
        public void setMatchingSpecialty(int v)                 { matchingSpecialty    = v; }
        public void setMatchingAndAvailable(int v)              { matchingAndAvailable = v; }
        public void setRecommendedSmeNames(List<String> v)      { recommendedSmeNames  = v; }
        public void setConflictSmeNames(List<String> v)         { conflictSmeNames     = v; }
    }
}
