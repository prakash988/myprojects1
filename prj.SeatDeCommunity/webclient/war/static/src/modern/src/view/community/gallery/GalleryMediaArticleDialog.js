/**
 *
 * @author simon.kohout
 * @since 24.04.2019
 */
Ext.define('SDSC.view.community.gallery.GalleryMediaArticleDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscGalleryMediaArticleDialog',

	requires: [
		'BC.Button',
		'BC.form.FormPanel',
		'BCCKE.HtmlEditor',
		'Ext.layout.Fit',
		'SDSC.i18n',
		'SDSC.plugin.ImageUploadPlugin',
		'SDSC.view.community.gallery.GalleryMediaArticleDialogController',
		'SDSC.view.community.gallery.GalleryMediaArticleDialogViewModel'
	],

	viewModel: { type: 'sdscGalleryMediaArticleDialogViewModel' },
	controller: /*  */ 'sdscGalleryMediaArticleDialogController',

	title: SDSC.i18n.text.KEY24,
	modal: true,

	layout: 'fit',
	width: '70%',

	listeners: {
		show: 'onShow'
	},

	items: [
		{
			xtype: 'bcFormPanel',
			padding: 0,
			buttons: [
				'->',
				BC.Button.createButtonSave({
					formBind: true,
					ui: 'action round',
					margin: '0 10 0 0',
					handler: function () {
						var form = this.up('bcFormPanel'),
							isValid = form && form.isValid();

						if (isValid) {
							this.lookupController().onSave(arguments);
						}
					},
				}),
				BC.Button.createButtonCancel({
					ui: 'action round grey',
					handler: 'onCancel'
				})

			],
			items: [{
				xtype: 'bcckeHtmlEditor',
				editing: false,
				height: 400,
				plugins: ['sdscImageUploadPlugin'],
				removeButtons: 'format,stylescombo',
				bind: {
					value: '{articleText}',
					editing: '{editing}'
				}
			}]
		}]
});