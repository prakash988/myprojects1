package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiExternalCustomerInfoITO}</p>
 * <p>Description: Information about the customer from the external system</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author jiri.pergl
 * @date 20. 3. 2014 8:00:56
 * @version $Rev$
 *
 */

@PlTO
/* HPTASK simon.kohout 07.10.2020 10:06 do we need this? */
@Deprecated
public interface BCiExternalCustomerInfoITO extends BCiExternalCustomerInfoTO, BCiInputDataObject {

}
