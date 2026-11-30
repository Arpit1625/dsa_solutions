class Solution(object):
    def twoSum(self, nums, target):
        """
        :type nums: List[int]
        :type target: int
        :rtype: List[int]
        """
        dict = {nums[0] : 0}
        for i in range (1 , len(nums)):
            if target - nums[i] in dict :
                return [i , dict[target - nums[i]] ]
            
            dict[nums[i]] = i

        return -1 , -1
        