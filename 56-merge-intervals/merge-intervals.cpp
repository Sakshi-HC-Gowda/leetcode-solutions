class Solution {
public:
    vector<vector<int>> merge(vector<vector<int>>& intervals) {

        // Sort by starting point
        sort(intervals.begin(), intervals.end());

        vector<vector<int>> result;

        int start = intervals[0][0];
        int end = intervals[0][1];

        for (int i = 1; i < intervals.size(); i++) {

            // Overlap
            if (intervals[i][0] <= end) {
                end = max(end, intervals[i][1]);
            }

            // No overlap
            else {
                result.push_back({start, end});

                start = intervals[i][0];
                end = intervals[i][1];
            }
        }

        // Add last interval
        result.push_back({start, end});

        return result;
    }
};