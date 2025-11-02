package com.bcpraha.prj.sdsc.dal.eo.salesman;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanStatus;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.salesman.BCcSalesmanStatusEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.salesman.BCcSalesmanTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSalesmanEO}
 * </p>
 * <p>
 * Description: The salesman EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2846 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSY_SALESMAN_ENTITY.ENTITY_NAME)
public class BCcSalesmanEO extends BCcCommonPersistentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_NULLABLE, unique = true)
	private BCcDataId salesmanId;

	@Nullable(BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_NULLABLE)
	@OneToOne(fetch = FetchType.EAGER, optional = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcUserEO user;

	@Nullable(BCcgMetadata.DSY_SALESMAN_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_SALESMAN_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SALESMAN_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_TYPE_NULLABLE)
	@Type(type = BCcSalesmanTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_TYPE_NULLABLE, length = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_TYPE_LENGTH)
	private BCnSalesmanType salesmanType;

	@Nullable(BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_STATUS_NULLABLE)
	@Type(type = BCcSalesmanStatusEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_STATUS_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_STATUS_NULLABLE, length = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_STATUS_LENGTH)
	private BCnSalesmanStatus salesmanStatus;

	@Nullable(BCcgMetadata.DSY_SALESMAN_ENTITY.EXTERNAL_SALESMAN_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DSY_SALESMAN_ENTITY.EXTERNAL_SALESMAN_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DSY_SALESMAN_ENTITY.EXTERNAL_SALESMAN_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_ENTITY.EXTERNAL_SALESMAN_NUMBER_NULLABLE, length = BCcgMetadata.DSY_SALESMAN_ENTITY.EXTERNAL_SALESMAN_NUMBER_LENGTH)
	private String externalSalesmanNumber;

	@OneToMany(mappedBy = BCcgEntityMetadata.SALESMAN_STATUS_HISTORY_EO.SALESMAN, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.SALESMAN_STATUS_HISTORY_EO.STATUS_CHANGE_DATE)
	private final Collection<BCcSalesmanStatusHistoryEO> salesmanStatusHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcSalesmanEO}
	 */
	public BCcSalesmanEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getSalesmanId();
	}

	/**
	 * @return the salesmanId
	 */
	public BCcDataId getSalesmanId() {
		return salesmanId;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
		if (user == null) {
			salesmanId = null;
		}
		else {
			salesmanId = user.getUserId();
		}
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @return the identifier of the dealer
	 */
	public BCcDataId getDealerId() {
		if (dealer == null) {
			return null;
		}
		else {
			return dealer.getDealerId();
		}
	}

	/**
	 * @param aDealer the dealer to set
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * @return the salesmanType
	 */
	public BCnSalesmanType getSalesmanType() {
		return salesmanType;
	}

	/**
	 * @param aSalesmanType the salesmanType to set
	 */
	public void setSalesmanType(BCnSalesmanType aSalesmanType) {
		salesmanType = aSalesmanType;
	}

	/**
	 * @return the salesmanStatus
	 */
	public BCnSalesmanStatus getSalesmanStatus() {
		return salesmanStatus;
	}

	/**
	 * @param aSalesmanStatus the salesmanStatus to set
	 */
	public void setSalesmanStatus(BCnSalesmanStatus aSalesmanStatus) {
		salesmanStatus = aSalesmanStatus;
	}

	/**
	 * @return the externalSalesmanNumber
	 */
	public String getExternalSalesmanNumber() {
		return externalSalesmanNumber;
	}

	/**
	 * @param aExternalSalesmanNumber the externalSalesmanNumber
	 */
	public void setExternalSalesmanNumber(String aExternalSalesmanNumber) {
		externalSalesmanNumber = aExternalSalesmanNumber;
	}

	/**
	 * @return the collection with salesman status history
	 */
	public Collection<BCcSalesmanStatusHistoryEO> getSalesmanStatusHistoryCollection() {
		return salesmanStatusHistoryCollection;
	}

}
