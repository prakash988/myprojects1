package com.bcpraha.prj.psafs.bl.common.util;

import java.util.List;

import org.springframework.util.CollectionUtils;

import com.bcpraha.common.common.filter.BCcgdDataFilterITO;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationITO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.util.common.BCsBeanUtils;
import com.bcpraha.common.util.common.BCsObjectUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;

/**
 * <p>
 * Title: {@link BCsGridUtils}
 * </p>
 * <p>
 * Description: Grid configuration utility methods.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 15.2.2013 14:57:37
 * @version $Rev$
 */
public class BCsGridUtils {

	/**
	 * Merges ITO and OTO configuration. The result is ITO object
	 * 
	 * @param aGridConfigurationITO ITO grid configuration
	 * @param aGridConfigurationOTO OTO grid configuration
	 * @return merged grid configuration
	 */
	public static BCiGridConfigurationITO mergeAndConvert2ConfigurationITO(
			BCiGridConfigurationITO aGridConfigurationITO,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCigdGridConfigurationITO gridConfigurationITO = new BCcgdGridConfigurationITO();

		if (aGridConfigurationITO == null && aGridConfigurationOTO == null) {
			return null;
		}
		if (aGridConfigurationOTO == null) {
			gridConfigurationITO = (BCigdGridConfigurationITO) aGridConfigurationITO;
		}
		else if (aGridConfigurationITO == null) {
			gridConfigurationITO.setAdvancedCriteria(aGridConfigurationOTO.getAdvancedCriteria());
			gridConfigurationITO.setSimpleCriteria(aGridConfigurationOTO.getSimpleCriteria());
			gridConfigurationITO.setIdGridConfig(aGridConfigurationOTO.getIdGridConfig());
			gridConfigurationITO.setName(aGridConfigurationOTO.getName());
			gridConfigurationITO.setRecordCount(aGridConfigurationOTO.getRecordCount());
			gridConfigurationITO.setSort(BCsObjectUtils.castObject(BCsBeanUtils.copyListObjects(
					BCcgdGridConfigSortITO.class,
					aGridConfigurationOTO.getSort())));
			gridConfigurationITO.setFields(BCsObjectUtils.castObject(BCsBeanUtils.copyListObjects(
					BCcgdGridConfigFieldITO.class,
					aGridConfigurationOTO.getFields())));
		}
		else {
			// we merge only sort and simple filter
			BCiAbstractFilterNode mergedSimpleFilters = BCsFilterUtils.mergeSimpleFilters(
					aGridConfigurationITO.getSimpleCriteria(),
					aGridConfigurationOTO.getSimpleCriteria());
			gridConfigurationITO.setSimpleCriteria(mergedSimpleFilters);

			List<BCiGridConfigSortITO> mergedConfigSort = mergeConfigSortOTO2ITO(aGridConfigurationITO.getSort(), aGridConfigurationOTO.getSort());

			gridConfigurationITO.setAdvancedCriteria(aGridConfigurationOTO.getAdvancedCriteria());
			gridConfigurationITO.setIdGridConfig(aGridConfigurationOTO.getIdGridConfig());
			gridConfigurationITO.setName(aGridConfigurationOTO.getName());
			gridConfigurationITO.setRecordCount(aGridConfigurationOTO.getRecordCount());
			gridConfigurationITO.setFields(BCsObjectUtils.castObject(BCsBeanUtils.copyListObjects(
					BCcgdGridConfigFieldITO.class,
					aGridConfigurationOTO.getFields())));
			gridConfigurationITO.setSort(mergedConfigSort);
			gridConfigurationITO.setSimpleCriteria(mergedSimpleFilters);
		}
		return gridConfigurationITO;
	}

	/**
	 * Merges ITO and OTO configuration. The result is ITO object
	 * 
	 * @param aGridConfigurationITO ITO grid configuration
	 * @param aGridConfigurationOTO OTO grid configuration
	 * @return merged grid configuration
	 */
	public static BCiGridConfigurationOTO mergeAndConvert2ConfigurationOTO(
			BCiGridConfigurationITO aGridConfigurationITO,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCigdGridConfigurationOTO gridConfigurationOTO = new BCcgdGridConfigurationOTO();

		if (aGridConfigurationITO == null && aGridConfigurationOTO == null) {
			return null;
		}
		if (aGridConfigurationITO == null) {
			gridConfigurationOTO = (BCigdGridConfigurationOTO) aGridConfigurationOTO;
		}
		else if (aGridConfigurationOTO == null) {
			gridConfigurationOTO.setAdvancedCriteria(aGridConfigurationITO.getAdvancedCriteria());
			gridConfigurationOTO.setSimpleCriteria(aGridConfigurationITO.getSimpleCriteria());
			gridConfigurationOTO.setIdGridConfig(aGridConfigurationITO.getIdGridConfig());
			gridConfigurationOTO.setName(aGridConfigurationITO.getName());
			gridConfigurationOTO.setRecordCount(aGridConfigurationITO.getRecordCount());
			gridConfigurationOTO.setSort(BCsObjectUtils.castObject(BCsBeanUtils.copyListObjects(
					BCcgdGridConfigSortOTO.class,
					aGridConfigurationITO.getSort())));
			gridConfigurationOTO.setFields(BCsObjectUtils.castObject(BCsBeanUtils.copyListObjects(
					BCcgdGridConfigFieldOTO.class,
					aGridConfigurationITO.getFields())));
		}
		else {
			// we merge only sort and simple filter
			BCiAbstractFilterNode mergedSimpleFilters = BCsFilterUtils.mergeSimpleFilters(
					aGridConfigurationITO.getSimpleCriteria(),
					aGridConfigurationOTO.getSimpleCriteria());
			gridConfigurationOTO.setSimpleCriteria(mergedSimpleFilters);

			List<BCiGridConfigSortOTO> mergedConfigSort = mergeConfigSortITO2OTO(aGridConfigurationITO.getSort(), aGridConfigurationOTO.getSort());

			gridConfigurationOTO.setAdvancedCriteria(aGridConfigurationITO.getAdvancedCriteria());
			gridConfigurationOTO.setIdGridConfig(aGridConfigurationITO.getIdGridConfig());
			gridConfigurationOTO.setName(aGridConfigurationITO.getName());
			gridConfigurationOTO.setRecordCount(aGridConfigurationITO.getRecordCount() != null ? aGridConfigurationITO.getRecordCount()
					: gridConfigurationOTO.getRecordCount());

			/* HPTASK roman.zakutny 19.2.2013 17:03:40 implement merging of fields */
			List<BCiGridConfigFieldITO> fields = aGridConfigurationITO.getFields();
			if (CollectionUtils.isEmpty(fields)) {
				gridConfigurationOTO.setFields(aGridConfigurationOTO.getFields());
			}
			else {
				gridConfigurationOTO.setFields(BCsObjectUtils.castObject(BCsBeanUtils.copyListObjects(
						BCcgdGridConfigFieldOTO.class,
						fields)));
			}
			gridConfigurationOTO.setSort(mergedConfigSort);
		}
		return gridConfigurationOTO;
	}

	/**
	 * Merges given structures and converts it to the data filter ITO.
	 *
	 * @param aDataFilterITO data filter ITO
	 * @param aGridConfigurationOTO grid configuration OTO
	 * @param <T> generic type
	 * @return filled data filter ITO
	 */
	public static <T> BCiDataFilterITO<T> mergeAndConvert2DataFilterITO(
			BCiDataFilterITO<T> aDataFilterITO,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCiGridConfigurationITO commonFilterITO = BCsGridUtils.mergeAndConvert2ConfigurationITO(aDataFilterITO, aGridConfigurationOTO);
		BCigdDataFilterITO<T> dataFilterITO = com.bcpraha.common.util.common.BCsObjectUtils.castObject(BCsBeanUtils.copyObjectProperties(
				BCcgdDataFilterITO.class,
				commonFilterITO));

		if (dataFilterITO != null) {
			if (aDataFilterITO != null) {
				dataFilterITO.setGridConfigCode(aDataFilterITO.getGridConfigCode());
				dataFilterITO.setStartIndex(aDataFilterITO.getStartIndex());
			}
			else {
				dataFilterITO.setGridConfigCode(null);
				dataFilterITO.setStartIndex(0);
			}
		}

		return dataFilterITO;
	}

	/**
	 * Converts a given object to data filter ITO.
	 * 
	 * @param aGridConfigurationOTO grid configuration OTO
	 * @param <T> generic type
	 * @return filled data filter ITO
	 */
	public static <T> BCiDataFilterITO<T> convert2DataFilterITO(BCiGridConfigurationOTO aGridConfigurationOTO) {
		return mergeAndConvert2DataFilterITO(null, aGridConfigurationOTO);
	}

	/**
	 * Merges a config sort of ITO and OTO. If are defined both filters and then winner is ITO from
	 * this combination.
	 * 
	 * @param aSort1 the sort config
	 * @param aSort2 the sort config
	 * @return merged store info
	 */
	private static List<BCiGridConfigSortITO> mergeConfigSortOTO2ITO(List<BCiGridConfigSortITO> aSort1, List<BCiGridConfigSortOTO> aSort2) {

		List<BCiGridConfigSortITO> mergedConfigSort;

		if (aSort1 == null && aSort2 == null) {
			mergedConfigSort = null;
		}
		else if (aSort1 == null) {
			mergedConfigSort = BCsObjectUtils.castObject(BCsBeanUtils.copyListObjects(
					BCcgdGridConfigSortITO.class,
					aSort2));
		}
		else {
			mergedConfigSort = aSort1;
		}

		return mergedConfigSort;
	}

	/**
	 * Merges a config sort of ITO and OTO. If are defined both filters and then winner is ITO from
	 * this combination.
	 * 
	 * @param aSort1 the sort config
	 * @param aSort2 the sort config
	 * @return merged store info
	 */
	private static List<BCiGridConfigSortOTO> mergeConfigSortITO2OTO(List<BCiGridConfigSortITO> aSort1, List<BCiGridConfigSortOTO> aSort2) {

		List<BCiGridConfigSortOTO> mergedConfigSort;

		if (aSort1 == null && aSort2 == null) {
			mergedConfigSort = null;
		}
		else if (aSort1 == null) {
			mergedConfigSort = aSort2;
		}
		else {
			mergedConfigSort = BCsObjectUtils.castObject(BCsBeanUtils.copyListObjects(
					BCcgdGridConfigSortOTO.class,
					aSort1));
		}

		return mergedConfigSort;
	}

}
