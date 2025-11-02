/**
 *
 * @author adam.dressler
 * @since 23.04.2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryImageUploadDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscGalleryImageUploadDialog',

	requires: [
		'BC.Button',
		'SDSC.component.batchImageUploadField.BatchImageUploadField',
		'SDSC.i18n'
	],

	width: 400,

	title: SDSC.i18n.text.MEDIEN_HOCHLADEN,

	buttons: [
		'->',
		BC.Button.createButtonSave({
			formBind: true,
			ui: 'action round',
			margin: '0 10 0 0',
			handler: 'onAddImages'
		}),
		BC.Button.createButtonCancel({
			ui: 'action round grey',
			handler: function (button) {
				button.up('bcDialogWindow').destroy();
			}
		})
	],

	items: [
		{
			xtype: 'sdscBatchImageUploadField',
			height: 500
		}
	]
});