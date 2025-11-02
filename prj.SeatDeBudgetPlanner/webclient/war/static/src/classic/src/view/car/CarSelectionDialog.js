/**
 * Car Selection Dialog
 *
 * @author adam.dressler
 * @since 28.05.2019
 */
Ext.define('SDBP.view.car.CarSelectionDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdbpCarSelectionDialog',

	requires: [
		'BC.component.Button',
		'BC.component.Button',
		'BC.component.form.FileUploadField',
		'Ext.toolbar.Fill'
	],
	bind: {
		title: '{carSelectionDialogTitle}'
	},

	width: 500,
	//height: 125,

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: false,
		buttons: [
			'->',
			BC.component.Button.createButtonUpload({
				modeBehavior: null,
				formBind: true,
				handler: 'selectCars'
			}),
			BC.component.Button.createButtonClose({
				handler: function () {
					this.up('bcDialogWindow').hide();
				}
			})
		],
		items: [
			{
				xtype: 'bcFileUploadField',
				flex: 1,
				reference: 'carSelectionFileUpload',
				allowBlank: false,
				bind: {
					value: '{uploadedDocument}'
				},
				acceptedFileTypes: ['xls', 'xlsx']
			}
		]
	}

});
