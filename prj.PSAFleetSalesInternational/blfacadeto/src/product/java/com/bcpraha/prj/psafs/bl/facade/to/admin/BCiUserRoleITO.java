package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiUserRoleITO}</p>
 * <p>Description: User role ITO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 553 $
 * @date 4.2.2013 17:38:40
 */
@PlTO
public interface BCiUserRoleITO extends BCiInputDataObject {

	/**
	 * @return the user role identifier
	 */
	@NotNull
	BCcDataId getUserRoleId();

	/**
	 * @return is confidential data access allowed
	 */
	boolean isConfidentialDataAccessible();

	/**
	 * @return sales area list
	 */
	@Valid
	List<BCiUserSalesAreaITO> getSalesAreaList();

	/**
	 * @return kam district id list
	 */
	@NotNull
	List<BCcDataId> getKamDistrictIdList();

}
