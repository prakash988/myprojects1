package com.bcpraha.prj.sdsc.dal.eo.salesman;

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
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanStatus;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.salesman.BCcSalesmanStatusEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.salesman.BCcSalesmanTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSalesmanStatusHistoryEO}
 * </p>
 * <p>
 * Description: Salesman status history EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 2.4.2012 7:57:30
 */

@Entity
@Table(name = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcSalesmanStatusHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_STATUS_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_STATUS_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_STATUS_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId salesmanStatusHistoryId;

	@Nullable(BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Nullable(BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_STATUS_NULLABLE)
	@Type(type = BCcSalesmanStatusEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_STATUS_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_STATUS_NULLABLE, length = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_STATUS_LENGTH)
	private BCnSalesmanStatus salesmanStatus;

	@Nullable(BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_TYPE_NULLABLE)
	@Type(type = BCcSalesmanTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_TYPE_NULLABLE, length = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.SALESMAN_TYPE_LENGTH)
	private BCnSalesmanType salesmanType;

	@Nullable(BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.STATUS_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.STATUS_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_STATUS_HISTORY_ENTITY.STATUS_CHANGE_DATE_NULLABLE)
	private Date statusChangeDate;

	/**
	 * Constructs {@link BCcSalesmanStatusHistoryEO}
	 */
	public BCcSalesmanStatusHistoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getSalesmanStatusHistoryId();
	}

	/**
	 * @return the salesmanStatusHistoryId
	 */
	public BCcDataId getSalesmanStatusHistoryId() {
		return salesmanStatusHistoryId;
	}

	/**
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @param aSalesman the salesman to set
	 */
	public void setSalesman(BCcSalesmanEO aSalesman) {
		salesman = aSalesman;
	}

	/**
	 * @return the status of salesman
	 */
	public BCnSalesmanStatus getSalesmanStatus() {
		return salesmanStatus;
	}

	/**
	 * @param aSalesmanStatus the status of salesman to set
	 */
	public void setSalesmanStatus(BCnSalesmanStatus aSalesmanStatus) {
		salesmanStatus = aSalesmanStatus;
	}

	/**
	 * @return the type of the salesman
	 */
	public BCnSalesmanType getSalesmanType() {
		return salesmanType;
	}

	/**
	 * @param aSalesmanType the type of the salesman to set
	 */
	public void setSalesmanType(BCnSalesmanType aSalesmanType) {
		salesmanType = aSalesmanType;
	}

	/**
	 * @return the statusChangeDate
	 */
	public Date getStatusChangeDate() {
		return statusChangeDate;
	}

	/**
	 * @param aStatusChangeDate the statusChangeDate to set
	 */
	public void setStatusChangeDate(Date aStatusChangeDate) {
		statusChangeDate = aStatusChangeDate;
	}

}
