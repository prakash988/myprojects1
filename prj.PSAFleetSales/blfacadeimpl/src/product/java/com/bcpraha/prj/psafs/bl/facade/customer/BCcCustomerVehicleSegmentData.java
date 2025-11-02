package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.List;

import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentValueOTO;

/**
 * <p>Title: {@link BCcCustomerVehicleSegmentData}</p>
 * <p>Description: Customer vehicle segment data</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 7. 4. 2014 15:04:52
 * @version $Rev$
 *
 */
public class BCcCustomerVehicleSegmentData {

	private final List<BCiVehicleSegmentItemOTO> vehicleSegmentList;
	private final BCiVehicleSegmentValueOTO totalVehicleCount;
	private final BCiVehicleSegmentValueOTO estimatedVehicleCount;

	/**
	 * Constructs {@link BCcCustomerVehicleSegmentData}
	 * 
	 * @param aVehicleSegmentList Vehicle segment list
	 * @param aTotalVehicleCount Total vehicle count
	 * @param aEstimatedVehicleCount Estimated vehicle count
	 */
	public BCcCustomerVehicleSegmentData(
			List<BCiVehicleSegmentItemOTO> aVehicleSegmentList,
			BCiVehicleSegmentValueOTO aTotalVehicleCount,
			BCiVehicleSegmentValueOTO aEstimatedVehicleCount) {
		super();
		vehicleSegmentList = aVehicleSegmentList;
		totalVehicleCount = aTotalVehicleCount;
		estimatedVehicleCount = aEstimatedVehicleCount;
	}

	/**
	 * @return the vehicleSegmentList
	 */
	public List<BCiVehicleSegmentItemOTO> getVehicleSegmentList() {
		return vehicleSegmentList;
	}

	/**
	 * @return the totalVehicleCount
	 */
	public BCiVehicleSegmentValueOTO getTotalVehicleCount() {
		return totalVehicleCount;
	}

	/**
	 * @return the estimatedVehicleCount
	 */
	public BCiVehicleSegmentValueOTO getEstimatedVehicleCount() {
		return estimatedVehicleCount;
	}

}