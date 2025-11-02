package com.bcpraha.prj.sdbp.dal.eo.budget.analysis;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisPromoteActionTransactionEO}
 * </p>
 * <p>
 * Description: budget analysis promote action transaction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/20/2021 8:59 AM
 */
@Entity
@Table(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcBudgetAnalysisPromoteActionTransactionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.BA_PROMOTE_ACTION_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.BA_PROMOTE_ACTION_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.BA_PROMOTE_ACTION_TRN_ID_NULLABLE, unique = true)
	private BCcDataId budgetAnalysisPromoteActionTransactionId;

	@Nullable(BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.BA_PROMOTE_ACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.BA_PROMOTE_ACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.BA_PROMOTE_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.BA_PROMOTE_ACTION_ID_NULLABLE)
	private BCcBudgetAnalysisPromoteActionEO budgetAnalysisPromoteAction;

	@Nullable(BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	private BCcPromoteActionEO promoteAction;

	@Nullable(BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	@Nullable(BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.PREFERRED_PA_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.PREFERRED_PA_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.PREFERRED_PA_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.PREFERRED_PA_VERSION_ID_NULLABLE)
	private BCcPromoteActionVersionEO preferredPromoteActionVersion;

	@Nullable(BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.IS_SELECTED_NULLABLE)
	private boolean isSelected;

	@Nullable(BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DBU_BA_PROMOTE_ACTION_TRN_ENTITY.ORIGINAL_CHANGE_DATE_NULLABLE)
	private Date originalChangeDate;

	/**
	 * Constructs {@link BCcBudgetAnalysisPromoteActionTransactionEO}
	 */
	public BCcBudgetAnalysisPromoteActionTransactionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBudgetAnalysisPromoteActionTransactionId();
	}

	/**
	 * @return budget analysis promote action transaction id
	 */
	public BCcDataId getBudgetAnalysisPromoteActionTransactionId() {
		return budgetAnalysisPromoteActionTransactionId;
	}

	/**
	 * @return budget analysis promote action
	 */
	public BCcBudgetAnalysisPromoteActionEO getBudgetAnalysisPromoteAction() {
		return budgetAnalysisPromoteAction;
	}

	/**
	 * @param aBudgetAnalysisPromoteAction budget analysis promote action
	 */
	public void setBudgetAnalysisPromoteAction(BCcBudgetAnalysisPromoteActionEO aBudgetAnalysisPromoteAction) {
		budgetAnalysisPromoteAction = aBudgetAnalysisPromoteAction;
	}

	/**
	 * @return promote action
	 */
	public BCcPromoteActionEO getPromoteAction() {
		return promoteAction;
	}

	/**
	 * @param aPromoteAction promote action
	 */
	public void setPromoteAction(BCcPromoteActionEO aPromoteAction) {
		promoteAction = aPromoteAction;
	}

	/**
	 * @return transaction
	 */
	public BCcTransactionEO getTransaction() {
		return transaction;
	}

	/**
	 * @param aTransaction transaction
	 */
	public void setTransaction(BCcTransactionEO aTransaction) {
		transaction = aTransaction;
	}

	/**
	 * @return preferred promote action version
	 */
	public BCcPromoteActionVersionEO getPreferredPromoteActionVersion() {
		return preferredPromoteActionVersion;
	}

	/**
	 * @param aPreferredPromoteActionVersion preferred promote action version
	 */
	public void setPreferredPromoteActionVersion(BCcPromoteActionVersionEO aPreferredPromoteActionVersion) {
		preferredPromoteActionVersion = aPreferredPromoteActionVersion;
	}

	/**
	 * @return is selected
	 */
	public boolean isSelected() {
		return isSelected;
	}

	/**
	 * @param aSelected is selected
	 */
	public void setSelected(boolean aSelected) {
		isSelected = aSelected;
	}

	/**
	 * @return the originalChangeDate
	 */
	public Date getOriginalChangeDate() {
		return originalChangeDate;
	}

	/**
	 * @param aOriginalChangeDate the originalChangeDate
	 */
	public void setOriginalChangeDate(Date aOriginalChangeDate) {
		originalChangeDate = aOriginalChangeDate;
	}
}
