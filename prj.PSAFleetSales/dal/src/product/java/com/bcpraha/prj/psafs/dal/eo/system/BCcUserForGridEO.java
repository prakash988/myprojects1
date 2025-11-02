package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcUserRoleEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcUserForGridEO}</p>
 * <p>Description: Task for grid EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 658 $
 * @date 3.2.2013 20:08:58
 */

@Entity
@Table(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcUserForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.USER_ID_FIELD_NAME, unique = true)
	private BCcDataId userId;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.LOGIN_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String loginName;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.FIRST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String firstName;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.LAST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String lastName;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.EMAIL_FIELD_NAME, insertable = false, updatable = false)
	private String email;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.VISIBLE_FIELD_NAME, insertable = false, updatable = false)
	private boolean visible;

	@Type(type = BCcUserRoleEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.PEUGEOT_USER_ROLE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnUserRole peugeotUserRole;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.PEUGEOT_SALES_AREAS_FIELD_NAME, insertable = false, updatable = false)
	private String peugeotSalesAreas;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.PEUGEOT_EXTERNAL_USER_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String peugeotExternalUserIdent;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.PEUGEOT_RRDI_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String peugeotRrdiNumber;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.PEUGEOT_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String peugeotDealerNumber;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.PEUGEOT_DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String peugeotDealerName;

	@Type(type = BCcUserRoleEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.CITROEN_USER_ROLE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnUserRole citroenUserRole;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.CITROEN_SALES_AREAS_FIELD_NAME, insertable = false, updatable = false)
	private String citroenSalesAreas;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.CITROEN_EXTERNAL_USER_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String citroenExternalUserIdent;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.CITROEN_RRDI_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String citroenRrdiNumber;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.CITROEN_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String citroenDealerNumber;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.CITROEN_DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String citroenDealerName;

	@Type(type = BCcUserRoleEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.DS_USER_ROLE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnUserRole dsUserRole;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.DS_SALES_AREAS_FIELD_NAME, insertable = false, updatable = false)
	private String dsSalesAreas;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.DS_EXTERNAL_USER_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String dsExternalUserIdent;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.DS_RRDI_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dsRrdiNumber;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.DS_DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dsDealerNumber;

	@Column(name = BCcgMetadata.V_USER_FOR_GRID_ENTITY.DS_DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dsDealerName;

	/**
	 * Constructs {@link BCcUserForGridEO}
	 */
	public BCcUserForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getUserId();
	}

	/**
	 * @return the userId
	 */
	public BCcDataId getUserId() {
		return userId;
	}

	/**
	 * @return the loginName
	 */
	public String getLoginName() {
		return loginName;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @return the visible
	 */
	public boolean isVisible() {
		return visible;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return the peugeotUserRole
	 */
	public BCnUserRole getPeugeotUserRole() {
		return peugeotUserRole;
	}

	/**
	 * @return the peugeotSalesAreas
	 */
	public String getPeugeotSalesAreas() {
		return peugeotSalesAreas;
	}

	/**
	 * @return the peugeotExternalUserIdent
	 */
	public String getPeugeotExternalUserIdent() {
		return peugeotExternalUserIdent;
	}

	/**
	 * @return the peugeotRrdiNumber
	 */
	public String getPeugeotRrdiNumber() {
		return peugeotRrdiNumber;
	}

	/**
	 * @return the peugeotDealerNumber
	 */
	public String getPeugeotDealerNumber() {
		return peugeotDealerNumber;
	}

	/**
	 * @return the peugeotDealerName
	 */
	public String getPeugeotDealerName() {
		return peugeotDealerName;
	}

	/**
	 * @return the citroenUserRole
	 */
	public BCnUserRole getCitroenUserRole() {
		return citroenUserRole;
	}

	/**
	 * @return the citroenSalesAreas
	 */
	public String getCitroenSalesAreas() {
		return citroenSalesAreas;
	}

	/**
	 * @return the citroenExternalUserIdent
	 */
	public String getCitroenExternalUserIdent() {
		return citroenExternalUserIdent;
	}

	/**
	 * @return the citroenRrdiNumber
	 */
	public String getCitroenRrdiNumber() {
		return citroenRrdiNumber;
	}

	/**
	 * @return the citroenDealerNumber
	 */
	public String getCitroenDealerNumber() {
		return citroenDealerNumber;
	}

	/**
	 * @return the citroenDealerName
	 */
	public String getCitroenDealerName() {
		return citroenDealerName;
	}

	/**
	 * @return the dsUserRole
	 */
	public BCnUserRole getDsUserRole() {
		return dsUserRole;
	}

	/**
	 * @return the dsSalesAreas
	 */
	public String getDsSalesAreas() {
		return dsSalesAreas;
	}

	/**
	 * @return the dsExternalUserIdent
	 */
	public String getDsExternalUserIdent() {
		return dsExternalUserIdent;
	}

	/**
	 * @return the dsRrdiNumber
	 */
	public String getDsRrdiNumber() {
		return dsRrdiNumber;
	}

	/**
	 * @return the dsDealerNumber
	 */
	public String getDsDealerNumber() {
		return dsDealerNumber;
	}

	/**
	 * @return the dsDealerName
	 */
	public String getDsDealerName() {
		return dsDealerName;
	}

}
