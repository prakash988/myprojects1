/**
 * Department utils
 *
 * @author simon.kohout
 * @since 17.12.2020
 */
Ext.define('SDSC.utils.DepartmentUtils', {


	singleton: true,

	constructor: function () {
		this.departments = {};

		var departmentConstants = SDSC.EnumMetadata.system.Department.constants;
		this.departments[departmentConstants.NEW_CARS.name.toUpperCase()] = departmentConstants.NEW_CARS.name.toLowerCase();
		this.departments[departmentConstants.AFTER_SALES.name.toUpperCase()] = departmentConstants.AFTER_SALES.name.toLowerCase();
	},

	/**
	 * @param departmentContext department code
	 * @returns {string} department name
	 */
	getDepartmentName: function (departmentContext) {
		var departmentName;

		for (var key in this.departments) {
			if (departmentContext === key) {
				departmentName = this.departments[key];
			}
		}

		return departmentName
	},

	/**
	 * @param {String} prefix - Prefix of component UI
	 * @returns {string} - UI name for component in color of department
	 */
	getDepartmentUI: function (prefix) {
		var departmentName = this.getDepartmentName(BC.department);
		if (departmentName) {
			return prefix + "-" + departmentName
		}
		return prefix;
	}

});