/**
 * Gallery media dialog
 *
 * @author juraj.mosko
 * @since 23.04.2019
 */
Ext.define('SDSC.community.widgets.gallery.GalleryMediaDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscGalleryMediaDialog',

	requires: [
		'BC.Button',
		'BC.component.DialogWindow',
		'BC.field.Checkbox',
		'BC.field.DisplayField',
		'BC.field.TextArea',
		'BC.field.TextField',
		'BC.form.FormPanel',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n',
		'SDSC.modelGen.community.gallery.GalleryMediaModificationDataOTOModel'
	],

	viewModel: { type: 'sdscGalleryMediaDialogViewModel' },
	controller: 'sdscGalleryMediaDialogController',

	title: SDSC.i18n.text.BILD_BEARBEITEN,

	minWidth: 400,
	maxWidth: 600,
	width: '60%',
	height: 600,

	layout: 'vbox',
	listeners: {
		show: function () {
			this.lookupController().onShow(this.galleryMediaId);
		}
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
					handler: 'onDelete',
					bind: {
						permissionLevel: '{deleteBtnBehavior}'
					}
				}),
				'->',
				BC.Button.createButtonSave({
					formBind: true,
					ui: 'action round',
					margin: '0 10 0 0',
					handler: 'onSave'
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
					padding: '0 10 0 0',
					flex: 1,
					items: [
						{
							xtype: 'container',
							layout: 'hbox',
							style: {
								'text-align': 'center',
								'background-color': 'black'
							},
							bind:
								{
									style:
										'height: 180px;' +
										'width: 240px;' +
										'background-size: contain;' +
										'background-repeat: no-repeat;' +
										'background-position: center;' +
										'margin: auto;' +
										'border: unset;' +
										'background-image: url(system/readImage.downmedia?imageType=SMALL&imageId={selectedRecord.thumbnailImageId});'
								}
						},
						{
							xtype: 'bcDisplayField',
							padding: '0 15 0 0',
							labelWidth: 150,
							flex: 0,
							label: SDSC.i18n.text.HOCHGELADEN,
							bind: {
								/* HPTASK juraj.mosko 23.04.2019 17:48 fix styling */
								html: '{galleryMediaData.' + SDSC.modelGen.community.gallery.GalleryMediaModificationDataOTOModel.metadata.createdAt.name + '} <br /> {galleryMediaData.' + SDSC.modelGen.community.gallery.GalleryMediaModificationDataOTOModel.metadata.memberUserName.name + '}'
							}
						},
						{
							xtype: 'bcTextField',
							labelAlign: 'left',
							labelWidth: 150,
							label: SDSC.i18n.text.BILDTITEL,
							metadata: SDSC.modelGen.community.gallery.GalleryMediaModificationDataOTOModel.metadata.mediaName
						},
						{
							xtype: 'bcCheckBox',
							labelWidth: 150,
							label: SDSC.i18n.text.KEY_VISUAL,
							metadata: SDSC.modelGen.community.gallery.GalleryMediaModificationDataOTOModel.metadata.mainMedia,
							bind: {
								permissionLevel: '{galleryMediaData.' + SDSC.modelGen.community.gallery.GalleryMediaModificationDataOTOModel.metadata.isMainMediaFieldModificationPermissionLevel.name + '}'
							}
						},
						{
							xtype: 'bcTextArea',
							labelAlign: 'left',
							cls: 'text-area-rounded-border',
							//height: 100,
							labelWidth: 150,
							label: SDSC.i18n.text.BILDBESCHREIBUNG,
							metadata: SDSC.modelGen.community.gallery.GalleryMediaModificationDataOTOModel.metadata.mediaDescription
						}
					]
				}
			]
		}
	]
});