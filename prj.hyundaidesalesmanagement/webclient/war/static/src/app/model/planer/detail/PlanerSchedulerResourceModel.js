/**
 * planer scheduler resource model
 *
 * @author vladislav.kostka
 * @since 14.02.2019
 */
Ext.define('HDSM.model.planer.detail.PlanerSchedulerResourceModel', {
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