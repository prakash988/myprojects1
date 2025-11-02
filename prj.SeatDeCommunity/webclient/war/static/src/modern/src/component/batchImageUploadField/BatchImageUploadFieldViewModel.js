/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 12.04.2019
 */
Ext.define('SDSC.component.batchImageUploadField.BatchImageUploadFieldViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscBatchImageUploadField',

	requires: [
		'BC.data.Store'
	],

	data: {
		imageFile: null,
		imageCropData: null
	},

	stores: {
		imageListStore: {
			type: 'bcStore'
		}
	}

});