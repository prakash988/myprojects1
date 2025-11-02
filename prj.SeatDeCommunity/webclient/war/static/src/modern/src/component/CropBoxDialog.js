/**
 *
 * @author adam.dressler
 * @since 11.04.2019
 */
Ext.define('SDSC.component.CropBoxDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscCropBoxDialog',

	requires: [
		'BC.Button',
		'BC.component.ImageCropBox',
		'SDSC.i18n'
	],

	title: SDSC.i18n.text.KEY65,
	modal: true,
	constrain: true,
	minWidth: 320,
	listeners: {
		show: 'onCropDialogShow'
	},
	items: [
		{
			xtype: 'bcImageCropBox',
			squareCrop: true,
			preserveRatio: true,
			bind: {
				file: '{imageFile}',
				cropData: '{imageCropData}'
			}
		}
	],
	buttons: [
		'->',
		BC.Button.createButtonSave({
			handler: 'onImageCropOk',
			text: SDSC.i18n.text.ZUSCHNEIDEN,
			ui: 'action round',
			disabled: true,
			margin: '0 10 0 0',
			bind: {
				disabled: '{!imageCropData}'
			}
		}),
		BC.Button.createButtonCancel({
			ui: 'round grey',
			handler: function () {
				this.lookupViewModel().set('imageFile', null);
				this.up('bcDialogWindow').hide();
				this.up('sdscMemberDetailWidget').lookupController().onImageModifyCancel();
			}
		})
	]
});