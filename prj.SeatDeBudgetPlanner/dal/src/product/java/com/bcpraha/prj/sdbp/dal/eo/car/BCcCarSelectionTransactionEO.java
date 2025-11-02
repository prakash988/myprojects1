package com.bcpraha.prj.sdbp.dal.eo.car;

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
 * Title: {@link BCcCarSelectionTransactionEO}
 * </p>
 * <p>
 * Description: car selection transaction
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
@Table(name = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.SEQUENCE_NAME)
})
public class BCcCarSelectionTransactionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.CAR_SELECTION_TRN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.CAR_SELECTION_TRN_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.CAR_SELECTION_TRN_ID_NULLABLE, unique = true)
	private BCcDataId carSelectionTransactionId;

	@Nullable(BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.CAR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.CAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.CAR_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.CAR_ID_NULLABLE)
	private BCcCarEO car;

	@Nullable(BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.TRANSACTION_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_SELECTION_TRN_ENTITY.TRANSACTION_ID_NULLABLE)
	private BCcTransactionEO transaction;

	/**
	 * Constructs {@link BCcCarSelectionTransactionEO}
	 */
	public BCcCarSelectionTransactionEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCarSelectionTransactionId();
	}

	/**
	 * @return car selection transaction id
	 */
	public BCcDataId getCarSelectionTransactionId() {
		return carSelectionTransactionId;
	}

	/**
	 * @return car
	 */
	public BCcCarEO getCar() {
		return car;
	}

	/**
	 * @param aCar car
	 */
	public void setCar(BCcCarEO aCar) {
		car = aCar;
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
