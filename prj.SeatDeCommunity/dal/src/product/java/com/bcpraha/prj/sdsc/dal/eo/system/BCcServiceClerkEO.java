package com.bcpraha.prj.sdsc.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcServiceClerkEO}
 * </p>
 * <p>
 * Description: Service clerk EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2846 $
 * @date 18.3.2016 17:26:58
 */

@Entity
@Table(name = BCcgMetadata.DSY_SERVICE_CLERK_ENTITY.ENTITY_NAME)
public class BCcServiceClerkEO extends BCcCommonPersistentEO {

	@Id
	@Column(name = BCcgMetadata.DSY_SERVICE_CLERK_ENTITY.SERVICE_CLERK_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SERVICE_CLERK_ENTITY.SERVICE_CLERK_ID_NULLABLE, unique = true)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SERVICE_CLERK_ENTITY.SERVICE_CLERK_ID_ROOT_PRIMARY_KEY))
	private BCcDataId serviceClerkId;

	@OneToOne(fetch = FetchType.EAGER, optional = BCcgMetadata.DSY_SERVICE_CLERK_ENTITY.SERVICE_CLERK_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SERVICE_CLERK_ENTITY.SERVICE_CLERK_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SERVICE_CLERK_ENTITY.SERVICE_CLERK_ID_NULLABLE)
	private BCcUserEO user;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_SERVICE_CLERK_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_SERVICE_CLERK_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_SERVICE_CLERK_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	/**
	 * Constructs {@link BCcServiceClerkEO}
	 */
	public BCcServiceClerkEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getServiceClerkId();
	}

	/**
	 * @return the serviceClerkId
	 */
	public BCcDataId getServiceClerkId() {
		return serviceClerkId;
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
			serviceClerkId = null;
		}
		else {
			serviceClerkId = user.getUserId();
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

}
