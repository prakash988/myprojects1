/**
 * ArticleDialog
 *
 * @author petr.darbujan
 * @since 09.08.2017
 */
Ext.define('SDSC.view.community.common.ArticleDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.sdscArticleDialog',

	requires: [
		'BC.component.Button',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BCCKE.HtmlEditor',
		'Ext.toolbar.Fill',
		'SDSC.i18n',
		'SDSC.plugin.ImageUploadPlugin',
		'SDSC.view.community.common.ArticleDialogController',
		'SDSC.view.community.common.ArticleDialogViewModel'
	],


	viewModel: { type: 'sdscArticleDialogViewModel' },
	controller: /*  */ 'sdscArticleDialogController',

	modal: true,
	bind: {
		title: '{title}'
	},
	layout: 'fit',
	width: '70%',
	height: 510,
	form: {
		buttons: [
			'->',
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				formBind: true
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onCancel'
			})
		],
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: SDSC.i18n.text.KEY21,
				labelWidth: 120,
				width: 500,
				allowBlank: false,
				forceSelection: true,
				listeners: {
					change: 'onForumChange'
				},
				bind: {
					hidden: '{forumTopicId}',
					disabled: '{forumTopicId}',
					store: '{availableForumListStore}',
					value: '{forumId}'
				}
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: SDSC.i18n.text.KEY9,
				labelWidth: 120,
				width: 500,
				allowBlank: false,
				forceSelection: true,
				bind: {
					disabled: '{forumTopicId}',
					hidden: '{forumTopicId}',
					store: '{availableForumCategoryListStore}',
					value: '{forumCategoryId}'
				}
			},
			{
				xtype: 'bcTextField',
				fieldLabel: SDSC.i18n.text.KEY33,
				labelWidth: 120,
				width: 500,
				allowBlank: false,
				bind: {
					hidden: '{forumTopicId}',
					disabled: '{forumTopicId}',
					value: '{forumTopicName}'
				}
			},
			{
				xtype: 'bcckeHtmlEditor',
				editing: true,
				plugins: {
					ptype: 'sdscImageUploadPlugin',
					parentSelector: 'component[isTab]'
				},
				listeners: {
					beforeCropDialogShow: 'onBeforeImageCropDialogShow',
					cropDialogHide: 'onImageCropDialogHide'
				},
				bind: {
					value: '{newArticleText}',
					editing: '{articleTextEditing}'
				}
			}
		]
	},

	/**
	 * If the forumTopicId param is
	 *   null - dialog is initialized for creation of new topic
	 *   string - dialog is initialized for creation of the topic-response
	 * @param {string|null} forumTopicId
	 */
	init: function (forumTopicId) {
		var vm = this.getViewModel();
		vm.set('forumTopicId', forumTopicId || null);
		vm.set('newArticleText', '');
		vm.set('articleTextEditing', true);
		vm.set('selectedForum', null);
		vm.set('selectedForumCategory', null);
		this.getForm().reset();
	}
});