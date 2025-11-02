/**
 * ArticleDialog
 *
 * @author Sreeraj Rajappan
 * @since 04-12-2018
 */
/* HPTASK simon.kohout 24.04.2019 10:47 it might be better to use it only as forumTopicArticleDialog  */
Ext.define('SDSC.view.community.common.ArticleDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscArticleDialog',

	requires: [
		'BC.Button',
		'BC.field.KeyValueCombo',
		'BC.field.TextField',
		'BC.form.FormPanel',
		'BCCKE.HtmlEditor',
		'Ext.layout.Fit',
		'SDSC.i18n',
		'SDSC.modelGen.community.forum.NewForumTopicITOModel',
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
	listeners: {
		show: function () {
			var vm = this.lookupViewModel(),
				forumCategoryId = vm.get('forumCategoryId'),
				selectedForumId = vm.get('selectedForumId');

			this.down('bcFormPanel').reset();
			vm.notify();
			this.lookupController().onShow(arguments);
			if (vm.get('isCategoryNameHidden')) {
				vm.set('forumCategoryId', forumCategoryId);
			}

			if (selectedForumId) {
				vm.set('forumId', selectedForumId);
			}
		}
	},
	items: [
		{
			xtype: 'bcFormPanel',
			padding: 0,
			defaults: {
				errorTarget: 'under'
			},
			buttons: [
				'->',
				BC.Button.createButtonSave({
					formBind: true,
					ui: 'action round',
					margin: '0 10 0 0',
					handler: function () {
						var form = this.up('bcFormPanel'),
							isValid = form && form.validate();

						if (isValid) {
							this.lookupController().onSave(arguments);
						}
					}
				}),
				BC.Button.createButtonCancel({
					ui: 'action round grey',
					handler: 'onCancel'
				})
			],
			items: [
				{
					xtype: 'bcKeyValueCombo',
					label: SDSC.i18n.text.KEY21,
					labelWidth: 120,
					minWidth: 380,
					maxWidth: 500,
					cls: 'default-margin-lr',
					allowBlank: false,
					required: true,
					requiredMessage: SDSC.i18n.text.BITTE_WAHLEN_SIE_EIN_FORUM_AUS,
					forceSelection: true,
					hidden: true,
					listeners: {
						change: 'onForumChange'
					},
					bind: {
						store: '{availableForumListStore}',
						hidden: '{isForumNameHidden}',
						disabled: '{forumTopicId || isForumNameHidden}'
					}
				},
				{
					xtype: 'bcKeyValueCombo',
					label: SDSC.i18n.text.KEY9,
					labelWidth: 120,
					minWidth: 380,
					maxWidth: 500,
					cls: 'default-margin-lr',
					allowBlank: false,
					forceSelection: true,
					required: true,
					requiredMessage: SDSC.i18n.text.BITTE_WAHLEN_SIE_EINE_KATEGORIE_AUS,
					bind: {
						store: '{availableForumCategoryListStore}',
						behavior: '{forumCategoryComboBehavior}',
						value: '{forumCategoryId}'
					}
				},
				{
					xtype: 'bcTextField',
					label: SDSC.i18n.text.KEY33,
					labelWidth: 120,
					minWidth: 380,
					maxWidth: 500,
					cls: 'default-margin-lrb',
					hidden: true,
					allowBlank: false,
					required: true,
					metadata: SDSC.modelGen.community.forum.NewForumTopicITOModel.metadata.forumTopicName,
					maxLength: 100,
					bind: {
						hidden: '{isTopicNameHidden}',
						disabled: '{forumTopicId}',
						value: '{forumTopicName}'
					}
				},
				{
					xtype: 'bcckeHtmlEditor',
					editing: false,
					plugins: ['sdscImageUploadPlugin'],
					removeButtons: 'format,stylescombo',
					bind: {
						value: '{newArticleText}',
						editing: '{articleTextEditing}'
					}
				}
			]
		}
	],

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
