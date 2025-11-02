/**
 *
 * @author adam.dressler
 * @since 11.04.2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscGalleryDialog',

	requires: [
		'BC.Button',
		'BC.component.DialogWindow',
		'BC.field.Checkbox',
		'BC.field.TextArea',
		'BC.field.TextField',
		'BC.form.FormPanel',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.component.batchImageUploadField.BatchImageUploadField',
		'SDSC.i18n',
		'SDSC.modelGen.community.gallery.GalleryModificationDataOTOModel'
	],

	viewModel: { type: 'sdscGalleryDialogViewModel' },
	controller: 'sdscGalleryDialogController',


	height: 520,
	width: 500,

	title: SDSC.i18n.text.GALERIE_ANLAGEN,

	layout: 'vbox',

	listeners: {
		show: function () {
			this.lookupController().onShow(this.highlightId);
		}
	},

	bind: {
		title: '{title}',
		width: '{width}'
	},

	items: [
		{
			xtype: 'bcFormPanel',
			flex: 1,
			layout: {
				type: 'hbox',
				align: 'stretch'
			},
			buttons: [
				BC.Button.createButtonDelete({
					ui: 'action round',
					margin: '0 10 0 0',
					handler: 'onDeleteGallery',
					bind: {
						permissionLevel: '{deleteBtnBehavior}'
					}
				}),
				'->',
				BC.Button.createButtonSave({
					formBind: true,
					ui: 'action round',
					margin: '0 10 0 0',
					handler: 'onSaveGallery'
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
					xtype: 'container',
					layout: 'vbox',
					flex: 1,
					items: [
						{
							xtype: 'bcTextField',
							labelAlign: 'left',
							required: true,
							allowBlank: true,
							labelWidth: 150,
							label: SDSC.i18n.text.KEY126,
							metadata: SDSC.modelGen.community.gallery.GalleryModificationDataOTOModel.metadata.galleryName
						},
						{
							xtype: 'bcCheckBox',
							labelWidth: 150,
							label: SDSC.i18n.text.GALLERY_IST_OFFEN,
							metadata: SDSC.modelGen.community.gallery.GalleryModificationDataOTOModel.metadata.active
						},
						{
							xtype: 'bcCheckBox',
							labelWidth: 150,
							label: SDSC.i18n.text.GALLERY_IST_SICHTBAR,
							metadata: SDSC.modelGen.community.gallery.GalleryModificationDataOTOModel.metadata.visible
						},
						{
							xtype: 'bcTextArea',
							labelAlign: 'left',
							cls: 'text-area-rounded-border',
							required: true,
							allowBlank: true,
							//height: 100,
							flex: 1,
							labelWidth: 150,
							label: SDSC.i18n.text.KEY137,
							metadata: SDSC.modelGen.community.gallery.GalleryModificationDataOTOModel.metadata.galleryDescription
						},
					]
				},
				{
					xtype: 'sdscBatchImageUploadField',
					margin: '0 0 0 20',
					flex: 1,
					hidden: true,
					//height: 380,
					cls: 'batch-image-upload-border',
					bind: {
						hidden: '{galleryId}'
					}
				}
			]
		}
	]
});