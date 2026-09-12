package com.leyoung.algorithm.sort;

import java.util.Arrays;

/**
 * 常见八大排序算法完整示例
 * 全部写在同一个类中，每个方法附带：算法思想、时间复杂度、空间复杂度、稳定性说明
 * 稳定排序：相等元素相对顺序不会改变；不稳定：相等元素顺序可能打乱
 */
public class SortDemo {

    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 3, 7, 6, 1, 8, 4};
        System.out.println("原始数组：" + Arrays.toString(arr));

        int[] arr1 = Arrays.copyOf(arr, arr.length);
        bubbleSort(arr1);
        System.out.println("冒泡排序：" + Arrays.toString(arr1));

        int[] arr2 = Arrays.copyOf(arr, arr.length);
        selectionSort(arr2);
        System.out.println("选择排序：" + Arrays.toString(arr2));

        int[] arr3 = Arrays.copyOf(arr, arr.length);
        insertSort(arr3);
        System.out.println("直接插入排序：" + Arrays.toString(arr3));

        int[] arr4 = Arrays.copyOf(arr, arr.length);
        shellSort(arr4);
        System.out.println("希尔排序：" + Arrays.toString(arr4));

        int[] arr5 = Arrays.copyOf(arr, arr.length);
        mergeSort(arr5, 0, arr5.length - 1);
        System.out.println("归并排序：" + Arrays.toString(arr5));

        int[] arr6 = Arrays.copyOf(arr, arr.length);
        quickSort(arr6, 0, arr6.length - 1);
        System.out.println("快速排序：" + Arrays.toString(arr6));

        int[] arr7 = Arrays.copyOf(arr, arr.length);
        heapSort(arr7);
        System.out.println("堆排序：" + Arrays.toString(arr7));

        int[] arr8 = Arrays.copyOf(arr, arr.length);
        radixSort(arr8);
        System.out.println("基数排序：" + Arrays.toString(arr8));
    }


    /**
     * 冒泡排序
     * 算法思想：重复遍历数组，两两比较相邻元素，如果前一个大于后一个就交换；每一轮冒泡都会把最大值“浮”到数组末尾。
     * 优化点：如果某一轮没有发生交换，代表数组已经有序，可以直接退出循环。
     * 时间复杂度：最好 O(n)（优化后有序）；最坏 O(n²)；平均 O(n²)
     * 空间复杂度：O(1) 原地排序
     * 稳定性：稳定排序
     * @param arr 待排序数组
     */
    public static void bubbleSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int len = arr.length;
        //外层控制轮数
        for (int i = 0; i < len - 1; i++) {
            boolean swapFlag = false;
            //每一轮结束后，末尾i个元素已经排好序，不需要再比较
            for (int j = 0; j < len - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapFlag = true;
                }
            }
            //本轮没有交换，数组整体有序，直接break
            if (!swapFlag) {
                break;
            }
        }
    }


    /**
     * 选择排序
     * 算法思想：分已排序区间和未排序区间。每一趟在未排序区间找到最小值下标，遍历结束后和未排序区间第一个元素交换。
     * 时间复杂度：最好O(n²)，最坏O(n²)，平均O(n²)
     * 空间复杂度：O(1) 原地排序
     * 稳定性：不稳定（交换操作会打乱相等元素顺序）
     * @param arr 待排序数组
     */
    public static void selectionSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int len = arr.length;
        for (int i = 0; i < len - 1; i++) {
            //保存最小值下标，初始为未排序第一个位置
            int minIndex = i;
            //遍历未排序区域寻找最小值下标
            for (int j = i + 1; j < len; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            //如果最小值不是当前位置，则交换
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
    }


    /**
     * 直接插入排序
     * 算法思想：把数组分为有序区和无序区；依次取出无序区第一个元素，向前遍历有序区，找到合适位置插入，后面元素统一后移。
     * 适合小规模、基本有序的数据
     * 时间复杂度：最好O(n)（数组已有序）；最坏O(n²)；平均O(n²)
     * 空间复杂度：O(1)
     * 稳定性：稳定排序
     * @param arr 待排序数组
     */
    public static void insertSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        //从第二个元素开始，第一个元素默认有序
        for (int i = 1; i < arr.length; i++) {
            //待插入的值
            int insertVal = arr[i];
            int j;
            //向前遍历有序数组，大于insertVal的值向后移动
            for (j = i - 1; j >= 0 && arr[j] > insertVal; j--) {
                arr[j + 1] = arr[j];
            }
            //插入到正确位置
            arr[j + 1] = insertVal;
        }
    }


    /**
     * 希尔排序（缩小增量插入排序）
     * 算法思想：是插入排序的优化版本。先定义一个增量gap，把数组按照gap分组，组内执行插入排序；不断缩小gap直到gap=1，退化为普通插入排序。
     * 让数组整体提前趋近有序，减少最后一轮插入排序的移动次数
     * 时间复杂度：最好O(n)；平均 O(n^1.3)；最坏 O(n²)
     * 空间复杂度：O(1)
     * 稳定性：不稳定（跨位置交换）
     * @param arr 待排序数组
     */
    public static void shellSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int len = arr.length;
        //初始增量为长度一半，不断折半缩小
        for (int gap = len / 2; gap > 0; gap /= 2) {
            //gap分组下，执行插入排序
            for (int i = gap; i < len; i++) {
                int temp = arr[i];
                int j;
                for (j = i - gap; j >= 0 && arr[j] > temp; j -= gap) {
                    arr[j + gap] = arr[j];
                }
                arr[j + gap] = temp;
            }
        }
    }


    /**
     * 归并排序（分治思想）
     * 算法思想：分：递归将数组对半切分成左右两个子数组，直到子数组长度为1；治：将两个有序子数组合并成一个有序数组。
     * 时间复杂度：最好/最坏/平均 O(nlogn)
     * 空间复杂度：O(n) 需要额外临时数组保存合并结果
     * 稳定性：稳定排序
     * @param arr 原始数组
     * @param left 左边界下标
     * @param right 右边界下标
     */
    public static void mergeSort(int[] arr, int left, int right) {
        //递归终止条件，区间只有一个元素
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        //递归拆分左半区间
        mergeSort(arr, left, mid);
        //递归拆分右半区间
        mergeSort(arr, mid + 1, right);
        //合并两个有序数组
        merge(arr, left, mid, right);
    }

    /**
     * 合并两个有序区间 [left,mid] 和 [mid+1,right]
     */
    private static void merge(int[] arr, int left, int mid, int right) {
        //临时数组存放合并结果
        int[] temp = new int[right - left + 1];
        int i = left;
        int j = mid + 1;
        int t = 0;

        //依次比较左右两个有序数组，小的值放入temp
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[t++] = arr[i++];
            } else {
                temp[t++] = arr[j++];
            }
        }
        //把左边剩余元素填充进temp
        while (i <= mid) {
            temp[t++] = arr[i++];
        }
        //把右边剩余元素填充进temp
        while (j <= right) {
            temp[t++] = arr[j++];
        }
        //将临时数组覆盖回原数组对应区间
        t = 0;
        while (left <= right) {
            arr[left++] = temp[t++];
        }
    }


    /**
     * 快速排序（分治+基准值）
     * 算法思想：选择一个基准pivot，遍历区间把小于pivot放左边，大于pivot放右边；基准归位；递归排序左区间、右区间。
     * 时间复杂度：最好O(nlogn)；平均O(nlogn)；最坏O(n²)（数组完全有序，基准选两端）
     * 空间复杂度：O(logn) ~ O(n) 递归栈消耗
     * 稳定性：不稳定排序
     * @param arr 待排序数组
     * @param left 左边界
     * @param right 右边界
     */
    public static void quickSort(int[] arr, int left, int right) {
        if (left >= right) {
            return;
        }
        //获取基准元素最终位置
        int pivotIndex = partition(arr, left, right);
        //递归排序左子区间
        quickSort(arr, left, pivotIndex - 1);
        //递归排序右子区间
        quickSort(arr, pivotIndex + 1, right);
    }

    private static int partition(int[] arr, int l, int r) {
        //选择最右侧作为基准值
        int pivot = arr[r];
        int i = l;
        for (int j = l; j < r; j++) {
            if (arr[j] < pivot) {
                //交换
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
                i++;
            }
        }
        //把基准放到分割点
        int temp = arr[i];
        arr[i] = arr[r];
        arr[r] = temp;
        return i;
    }


    /**
     * 堆排序
     * 算法思想：利用大顶堆特性（父节点 >= 子节点）。1.构建大顶堆；2.堆顶最大值和末尾元素交换；堆长度减一，重新调整堆；循环直到全部有序。
     * 时间复杂度：最好/最坏/平均 O(nlogn)
     * 空间复杂度：O(1) 原地排序
     * 稳定性：不稳定排序
     * @param arr 待排序数组
     */
    public static void heapSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        int len = arr.length;
        //构建初始大顶堆，从最后一个非叶子节点向前调整
        for (int i = len / 2 - 1; i >= 0; i--) {
            adjustHeap(arr, i, len);
        }
        //依次交换堆顶与末尾元素，然后重新堆化
        for (int i = len - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            adjustHeap(arr, 0, i);
        }
    }

    /**
     * 调整堆，维护大顶堆性质
     * @param arr 数组
     * @param parent 当前父节点下标
     * @param heapSize 当前堆有效长度
     */
    private static void adjustHeap(int[] arr, int parent, int heapSize) {
        int temp = arr[parent];
        //左孩子下标
        int left = parent * 2 + 1;
        while (left < heapSize) {
            //右孩子下标
            int right = left + 1;
            //选出左右孩子更大的那个
            if (right < heapSize && arr[right] > arr[left]) {
                left = right;
            }
            //父节点已经大于最大子节点，停止调整
            if (temp >= arr[left]) {
                break;
            }
            //把子节点值赋值给父节点
            arr[parent] = arr[left];
            //向下继续遍历
            parent = left;
            left = parent * 2 + 1;
        }
        arr[parent] = temp;
    }


    /**
     * 基数排序（非比较排序）
     * 算法思想：基于数值每一位进行排序，从最低位到最高位依次执行桶排序。适合整数；不能排负数/小数。
     * 时间复杂度：O(d * n)，d代表数字最大位数
     * 空间复杂度：O(n)，需要桶数组存放临时数据
     * 稳定性：稳定排序
     * @param arr 待排序数组（非负整数）
     */
    public static void radixSort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        //获取数组最大值，确定最大位数
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        //计算最大值的位数
        int digitCount = String.valueOf(max).length();
        //10个桶（0~9）
        int[][] bucket = new int[10][arr.length];
        //记录每个桶里面存放多少个数据
        int[] bucketCount = new int[10];

        //依次处理个位、十位、百位...
        for (int digit = 1; digit <= digitCount; digit++) {
            //清空桶计数
            Arrays.fill(bucketCount, 0);
            //放入对应桶
            for (int val : arr) {
                //取出当前位数字
                int posNum = (val / (int) Math.pow(10, digit - 1)) % 10;
                bucket[posNum][bucketCount[posNum]++] = val;
            }
            //从桶依次取回覆盖原数组
            int index = 0;
            for (int i = 0; i < 10; i++) {
                if (bucketCount[i] > 0) {
                    for (int k = 0; k < bucketCount[i]; k++) {
                        arr[index++] = bucket[i][k];
                    }
                }
            }
        }
    }

}