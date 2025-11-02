package com.bcpraha.prj.hdsm.dal.common.utils;

import java.util.ArrayList;
import java.util.List;

import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldTO;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCcSingleLeftFieldValue;
import com.bcpraha.common.util.filter.BCiLeftFieldValue;
import com.bcpraha.prj.hdsm.common.to.grid.BCiHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.grid.BCigdHdsmDataFilterITO;

/**
 * <p>
 * Title: {@link BCsFilterUtils}
 * </p>
 * <p>
 * Description:  Utils for filters
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 19-05-2023 12:19
 */
public class BCsFilterUtils extends com.bcpraha.common.util.filter.BCsFilterUtils {
	/**
	 * @param aFields       list of field instances to be converted to list of names
	 * @param aSelectedOnly declares, whether only selected fields should be converted
	 * @return list of names (strings)
	 */
	public static List<String> convertFields2FieldNames(List<? extends BCiGridConfigFieldTO> aFields, boolean aSelectedOnly) {
		List<String> fields = new ArrayList<>();
		if (aFields != null && aFields.size() > 0) {
			for (BCiGridConfigFieldTO field : aFields) {
				if (!aSelectedOnly || field.getIsSelected()) {
					fields.add(field.getName());
				}
			}
		}
		return fields;
	}
	/**
	 * Finds and returns the first occurrence of the given binary condition node (identified by the
	 * single left field value)
	 *
	 * @param aFilter                     a filter to be analyzed
	 * @param aSingleLeftFieldValueToFind a left field value that identifies the binary condition
	 * @return first occurrence of the logical node represented by the left field value,
	 * <code>null</code> if the node is not found
	 */
	public static BCcFilterBinaryCondition<?> findLogicalNodeInFilter(
			final BCiDataFilterITO<?> aFilter,
			final BCcSingleLeftFieldValue aSingleLeftFieldValueToFind) {

		BCcFilterBinaryCondition<?> result = findLogicalNode(aSingleLeftFieldValueToFind, aFilter.getSimpleCriteria());
		if (result == null) {
			result = findLogicalNode(aSingleLeftFieldValueToFind, aFilter.getAdvancedCriteria());
		}

		return result;
	}


	/**
	 * @param aSingleLeftFieldValueToFind node to be found
	 * @param aFilterNode                 filter node to be searched in
	 * @return found node or <code>null</code> if such node does not exist
	 */
	public static BCcFilterBinaryCondition<?> findLogicalNode(
			final BCcSingleLeftFieldValue aSingleLeftFieldValueToFind,
			final BCiAbstractFilterNode aFilterNode) {

		if (aFilterNode == null) {
			return null;
		}

		// Handling logical nodes. Each logical node has at least one child
		// node.
		if (BCiAbstractFilterNode.BCnNodeType.LOGICAL.equals(aFilterNode.getNodeType())) {
			BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aFilterNode;
			for (BCiAbstractFilterNode child : logicalNode.getChildList()) {
				BCcFilterBinaryCondition<?> result = findLogicalNode(aSingleLeftFieldValueToFind, child);
				if (result != null) {
					return result;
				}
			}
		}
		else if (aFilterNode.getNodeType().equals(BCiAbstractFilterNode.BCnNodeType.CONDITION)) {
			// Handling condition node. These nodes are leafs in the filter
			// tree.
			BCcFilterBinaryCondition<?> conditionNode = (BCcFilterBinaryCondition<?>) aFilterNode;

			if (conditionNode.getLeftFieldValue().getLeftFieldValueType().equals(BCiLeftFieldValue.BCnLeftFieldValueType.DOUBLE)) {
				throw new IllegalArgumentException("Conditions with arithmetic operation between fields are not supported!");
			}
			BCcSingleLeftFieldValue leftFieldValue = (BCcSingleLeftFieldValue) conditionNode.getLeftFieldValue();

			if (leftFieldValue.getFieldName().equals(aSingleLeftFieldValueToFind.getFieldName())
					&& leftFieldValue.getLeftFieldValueType().equals(aSingleLeftFieldValueToFind.getLeftFieldValueType())) {
				return conditionNode;
			}
		}
		else {
			throw new IllegalArgumentException("No such node type supported [" + aFilterNode.getNodeType() + "]");
		}

		return null;
	}
	/**
	 * Remove all occurrences of the given binary condition node (identified by the single left field
	 * value)
	 *
	 * @param aFilter                        a filter to be modified
	 * @param aSingleLeftFieldValueToReplace a left field value that identifies the binary condition
	 *                                       to be removed
	 */
	public static void removeLogicalNodeInFilter(
			final BCiHdsmDataFilterITO aFilter,
			final BCcSingleLeftFieldValue aSingleLeftFieldValueToReplace) {

		modifyLogicalNodeInFilter(aFilter, aSingleLeftFieldValueToReplace, null);
	}

	/**
	 * @param aFilter               filter to be modified
	 * @param aSingleLeftFieldValue left field filter node to be found
	 * @param aNewConditionValue    if <code>null</code> then the aSingleLeftFiledValue will be removed
	 *                              only, in other cases it is replaced by the value of aNewConditionValue
	 */
	private static void modifyLogicalNodeInFilter(
			final BCiHdsmDataFilterITO aFilter,
			final BCcSingleLeftFieldValue aSingleLeftFieldValue,
			final BCcFilterBinaryCondition<?> aNewConditionValue) {

		boolean result = modifyLogicalNode(aFilter.getSimpleCriteria(), aSingleLeftFieldValue, aNewConditionValue);
		if (result) {
			((BCigdHdsmDataFilterITO) aFilter).setSimpleCriteria(null);
		}

		result = modifyLogicalNode(aFilter.getAdvancedCriteria(), aSingleLeftFieldValue, aNewConditionValue);
		if (result) {
			((BCigdHdsmDataFilterITO) aFilter).setAdvancedCriteria(null);
		}
	}

	/**
	 * @param aFilterNode                 filter node to be modified
	 * @param aSingleLeftFieldValueToFind node to be replaced
	 * @param aNewConditionValue          new value of the replacement or <code>null</code> if only removal
	 *                                    should be perfomed
	 * @return <code>true</code> if the node should be removed by parent (see the recursion logic)
	 */
	public static boolean modifyLogicalNode(
			final BCiAbstractFilterNode aFilterNode,
			final BCcSingleLeftFieldValue aSingleLeftFieldValueToFind,
			final BCcFilterBinaryCondition<?> aNewConditionValue) {

		if (aFilterNode == null) {
			return false;
		}

		if (BCiAbstractFilterNode.BCnNodeType.LOGICAL.equals(aFilterNode.getNodeType())) {
			BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aFilterNode;
			List<BCiAbstractFilterNode> childrenToBeRemoved = new ArrayList<>();

			for (BCiAbstractFilterNode child : logicalNode.getChildList()) {
				boolean remove = modifyLogicalNode(child, aSingleLeftFieldValueToFind, aNewConditionValue);
				if (remove) {
					childrenToBeRemoved.add(child);
				}
			}

			if (childrenToBeRemoved.size() > 0) {
				logicalNode.getChildList().removeAll(childrenToBeRemoved);

				if (aNewConditionValue != null) {
					logicalNode.getChildList().add(aNewConditionValue);
				}
			}

			if (logicalNode.getChildList().size() == 0) {
				return true;
			}
		}
		else if (aFilterNode.getNodeType().equals(BCiAbstractFilterNode.BCnNodeType.CONDITION)) {
			// Handling condition node. These nodes are leafs in the filter
			// tree.
			BCcFilterBinaryCondition<?> conditionNode = (BCcFilterBinaryCondition<?>) aFilterNode;

			if (conditionNode.getLeftFieldValue().getLeftFieldValueType().equals(BCiLeftFieldValue.BCnLeftFieldValueType.DOUBLE)) {
				throw new IllegalArgumentException("Conditions with arithmetic operation between fields are not supported!");
			}
			BCcSingleLeftFieldValue leftFieldValue = (BCcSingleLeftFieldValue) conditionNode.getLeftFieldValue();

			if (leftFieldValue.getFieldName().equals(aSingleLeftFieldValueToFind.getFieldName())
					&& leftFieldValue.getLeftFieldValueType().equals(aSingleLeftFieldValueToFind.getLeftFieldValueType())) {

				return true;
			}
		}
		else {
			throw new IllegalArgumentException("No such node type supported [" + aFilterNode.getNodeType() + "]");
		}

		return false;
	}

}
