/**
 * TODO - add description
 *
 * @author User
 * @since 20-06-2018
 */
Ext.define('PSAFS.model.admin.CarModelSetMemberItemModel', {
	extend: 'PSAFS.modelGen.admin.CarModelSetMemberItemOTOModel',

	statics: {
		metadata: {
			carBodyConditionText: { dataType: 'String', name: 'carBodyConditionText' },
			carDesignConditionText: { dataType: 'String', name: 'carDesignConditionText' },
			carEngineConditionText: { dataType: 'String', name: 'carEngineConditionText' },
			carFuelTypeConditionText: { dataType: 'String', name: 'carFuelTypeConditionText' },
			carGearBoxConditionText: { dataType: 'String', name: 'carGearBoxConditionText' },
			carModelYearConditionText: { dataType: 'String', name: 'carModelYearConditionText' },
			carUtilizationConditionText: { dataType: 'String', name: 'carUtilizationConditionText' },
			countryConditionText: { dataType: 'String', name: 'countryConditionText' },
			customerSegmentConditionText: { dataType: 'String', name: 'customerSegmentConditionText' }
		}
	},

	fields: [
		{ name: 'carBodyConditionText', type:'string',  calculate: function (data) {return Ext.isObject(data.carBodyCondition) ? data.carBodyCondition.value: null;}},
		{ name: 'carDesignConditionText', type:'string',  calculate: function (data) {return Ext.isObject(data.carDesignCondition) ? data.carDesignCondition.value: null;} },
		{ name: 'carEngineConditionText', type:'string',  calculate: function (data) {return Ext.isObject(data.carEngineCondition) ? data.carEngineCondition.value: null;} },
		{ name: 'carFuelTypeConditionText', type:'string',  calculate: function (data) {return Ext.isObject(data.carFuelTypeCondition) ? data.carFuelTypeCondition.value: null;} },
		{ name: 'carGearBoxConditionText', type:'string',  calculate: function (data) {return Ext.isObject(data.carGearBoxCondition) ? data.carGearBoxCondition.value: null;} },
		{ name: 'carModelYearConditionText', type:'string',  calculate: function (data) {return Ext.isObject(data.carModelYearCondition) ? data.carModelYearCondition.value: null;} },
		{ name: 'carUtilizationConditionText', type:'string',  calculate: function (data) {return Ext.isObject(data.carUtilizationCondition) ? data.carUtilizationCondition.value: null;} },
		{ name: 'countryConditionText', type:'string',  calculate: function (data) {return Ext.isObject(data.countryCondition) ? data.countryCondition.value: null;} },
		{ name: 'customerSegmentConditionText', type:'string',  calculate: function (data) {return Ext.isObject(data.customerSegmentCondition) ? data.customerSegmentCondition.value: null;} }
	]

	/*
	Uncomment to add validation rules
	validators: {
		age: 'presence',
		name: { type: 'length', min: 2 },
		gender: { type: 'inclusion', list: ['Male', 'Female'] },
		username: [
			{ type: 'exclusion', list: ['Admin', 'Operator'] },
			{ type: 'format', matcher: /([a-z]+)[0-9]{2,3}/i }
		]
	}
	*/

	/*
	Uncomment to add a rest proxy that syncs data with the back end.
	proxy: {
		type: 'rest',
		url : '/users'
	}
	*/
});