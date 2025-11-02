package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.util.Objects;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisGroupingKey}
 * </p>
 * <p>
 * Description: Budget analysis grouping key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.05.2021 10:52
 */
public class BCcBudgetAnalysisGroupingKey {

	private final boolean isTotal;
	private final String label;
	private final BCcDataId ident;

	/* Filters */
	private final Set<BCcBudgetAnalysisCondition> cumulativeConditionSet;

	/**
	 * Instantiates budget analysis grouping key.
	 *
	 * @param aIsTotal is total
	 * @param aIdent ident
	 * @param aLabel label
	 * @param aCumulativeConditionSet cumulative conditions
	 */
	public BCcBudgetAnalysisGroupingKey(
			boolean aIsTotal,
			BCcDataId aIdent,
			String aLabel,
			Set<BCcBudgetAnalysisCondition> aCumulativeConditionSet) {
		isTotal = aIsTotal;
		ident = aIdent;
		label = aLabel;
		cumulativeConditionSet = aCumulativeConditionSet;
	}

	/**
	 * @return the total
	 */
	public boolean isTotal() {
		return isTotal;
	}

	/**
	 * Gets label.
	 *
	 * @return the label
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * Gets ident.
	 *
	 * @return the ident
	 */
	public BCcDataId getIdent() {
		return ident;
	}

	/**
	 * Gets cumulative condition set.
	 *
	 * @return the cumulative condition set
	 */
	public Set<BCcBudgetAnalysisCondition> getCumulativeConditionSet() {
		return cumulativeConditionSet;
	}

	@Override
	public boolean equals(Object aO) {
		if (this == aO) {
			return true;
		}
		if (aO == null || getClass() != aO.getClass()) {
			return false;
		}
		BCcBudgetAnalysisGroupingKey that = (BCcBudgetAnalysisGroupingKey) aO;
		return isTotal == that.isTotal && Objects.equals(ident, that.ident);
	}

	@Override
	public int hashCode() {
		return Objects.hash(isTotal, ident);
	}
}
