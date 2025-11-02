package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.resource.BCiDataDocumentBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCiCustomerDocumentBrowseViewOTO}
 * </p>
 * <p>
 * Description: Customer document browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Jun 2, 2014 3:17:03 PM
 */
@PlTO
public interface BCiCustomerDocumentBrowseViewOTO extends BCiDataDocumentBrowseViewOTO<BCiCustomerDocumentItemOTO> {
}
