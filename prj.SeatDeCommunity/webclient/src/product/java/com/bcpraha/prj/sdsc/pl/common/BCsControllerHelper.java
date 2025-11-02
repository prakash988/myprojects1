package com.bcpraha.prj.sdsc.pl.common;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCcSingleRightValue;

/**
 * <p>
 * Title: {@link BCsControllerHelper}
 * </p>
 * <p>
 * Description: Helper for controllers
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 17. 3. 2014 8:06:54
 */

public final class BCsControllerHelper {

	/**
	 * Creates normalized string which is used as the parameters for the url.
	 *
	 * @param aUrlParams parameters
	 * @return normalized string for url params.
	 */
	public static String buildUrlParams(Map<String, String> aUrlParams) {
		if (!aUrlParams.isEmpty()) {
			List<String> params = new ArrayList<>(aUrlParams.size());
			for (String param : aUrlParams.keySet()) {
				params.add(param + "=" + aUrlParams.get(param));
			}
			return "?" + StringUtils.join(params, "&");
		}
		return "";
	}

	/**
	 * Decodes combo search pattern/ query from filter node. This is just temp. solution. The JS should send just string intead of filter node...
	 *
	 * @param aSearchPattern search pattern
	 * @return original pattern
	 */
	public static String decodeSearchPattern(BCiAbstractFilterNode aSearchPattern) {
		String value = null;
		if (aSearchPattern instanceof BCcFilterLogicalNode) {
			BCcFilterLogicalNode filterLogicalNode = (BCcFilterLogicalNode) aSearchPattern;

			if (!CollectionUtils.isEmpty(filterLogicalNode.getChildList()) && filterLogicalNode.getChildList().size() == 1) {
				BCiAbstractFilterNode filterNode = filterLogicalNode.getChildList().get(0);

				if (filterNode instanceof BCcFilterBinaryCondition<?>) {
					BCcFilterBinaryCondition<?> filterBinaryCondition = (BCcFilterBinaryCondition<?>) filterNode;

					if (filterBinaryCondition.getRightValue() != null && filterBinaryCondition.getRightValue() instanceof BCcSingleRightValue<?>) {
						BCcSingleRightValue<?> singleRightValue = (BCcSingleRightValue<?>) filterBinaryCondition.getRightValue();

						if (singleRightValue.getValue() != null && singleRightValue.getValue() instanceof String) {
							value = (String) singleRightValue.getValue();
						}
					}
				}
			}
		}
		return value;
	}

}
