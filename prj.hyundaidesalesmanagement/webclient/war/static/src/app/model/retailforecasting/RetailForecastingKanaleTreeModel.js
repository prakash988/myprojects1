/**
 * planer scheduler resource model
 *
 * @author jakub.moravec
 * @since 20.10.2020
 */
Ext.define('HDSM.model.retailforecasting.RetailForecastingKanaleTreeModel', {
	extend: 'Sch.model.Resource',

	requires: [
		'HDSM.modelGen.planer.detail.PlanerResourceOTOModel',
		'HDSM.modelGen.planer.detail.PlanerModelGrpResourceOTOModel'
	],

	nameField: HDSM.modelGen.planer.detail.PlanerModelGrpResourceOTOModel.metadata.name.name,

	fields: [
		/**
		 * Class name for the row (typically: odd-row, even-row, empty-row).
		 */
		{ cls: 'Name', type: 'string' }
	],

	customizableFields: HDSM.modelGen.planer.detail.PlanerResourceOTOModel.fields
});