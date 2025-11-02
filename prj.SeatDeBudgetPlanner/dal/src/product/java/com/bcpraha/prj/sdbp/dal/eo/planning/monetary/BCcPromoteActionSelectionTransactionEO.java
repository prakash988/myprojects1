package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionSelectionTransactionEO}
 * </p>
 * <p>
 * Description: promote action selection transaction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/15/2021 9:50 AM
 */

@Entity
@Table(name = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionSelectionTransactionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.PA_SELECTION_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.PA_SELECTION_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.PA_SELECTION_TRN_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionSelectionTransactionId;

	@Nullable(BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.PROMOTE_ACTION_ID_NULLABLE)
	private BCcPromoteActionEO promoteAction;

	@Nullable(BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SELECTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	/**
	 * Constructs {@link BCcPromoteActionSelectionTransactionEO}
	 */
	public BCcPromoteActionSelectionTransactionEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getPromoteActionSelectionTransactionId();
	}

	/**
	 * @return promote action selection transaction id
	 */
	public BCcDataId getPromoteActionSelectionTransactionId() {
		return promoteActionSelectionTransactionId;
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
}
