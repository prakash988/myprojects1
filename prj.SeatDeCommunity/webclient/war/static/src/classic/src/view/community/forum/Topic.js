/**
 * Topic view.
 *
 * @author jan.milota
 * @since 21.10.2016
 */
Ext.define('SDSC.view.community.forum.Topic', {
	extend: 'Ext.Container',
	alias: 'widget.sdscTopic',

	requires: [
		'BC.component.Button',
		'BC.component.FormDialogWindow',
		'BC.component.ToggleButton',
		'BC.component.form.DateField',
		'BCCKE.HtmlEditor',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDSC.component.common.Widget',
		'SDSC.component.community.article.ArticleList',
		'SDSC.component.community.forum.ForumBreadcrumbs',
		'SDSC.component.community.search.SearchContainer',
		'SDSC.i18n',
		'SDSC.modelGen.community.forum.ForumTopicViewOTOModel',
		'SDSC.view.community.forum.TopicController',
		'SDSC.view.community.forum.TopicViewModel'
	],

	uses: [
		'SDSC.plugin.ImageUploadPlugin'
	],

	controller: 'sdscTopicController',
	viewModel: { type: 'sdscTopicViewModel' },

	isTab: true,   // to be selected by query to identify container where  dialogs will be places (to be centered here, used by e.g. ImageUploadPlugin)

	listeners: {
		activate: 'onActivate',
		deactivate: 'onDeactivate'
	},

	bind: {
		scrollTarget: '{scrollTarget}'
	},

	setScrollTarget: function (recordId) {

		if (!recordId) {
			return;
		}

		var me = this,
			articleGrid = this.lookupReference('articleGrid'),
			item = articleGrid.getItemById(recordId),
			cb = function () {
				item.getEl().scrollIntoView(articleGrid.body.dom, null, true);
			};

		(item && item.rendered)
			? cb()
			: me.on({ afterrender: cb, scope: item, single: true });
	},

	lazyItems: [
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'articleDialog',
			modal: false,
			title: SDSC.i18n.text.KEY24,
			layout: 'fit',
			width: '70%',
			height: 510,
			form: {
				buttons: [
					'->',
					BC.component.Button.createButtonSave({
						handler: 'onCreateArticle',
						formBind: true
					}),
					BC.component.Button.createButtonCancel({
						handler: 'onCreateArticleCancel'
					})
				],
				items: [
					{
						xtype: 'bcckeHtmlEditor',
						editing: true,
						plugins: {
							ptype: 'sdscImageUploadPlugin',
							parentSelector: 'sdscTopic'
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
			}
		},
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'visibilityDialog',
			modal: false,
			title: SDSC.i18n.text.KEY3,
			form: {
				buttons: [
					BC.component.Button.createButtonSave({
						formBind: true,
						handler: 'onEnableVisibility'
					}),
					BC.component.Button.createButtonCancel({
						handler: 'onCancelEnableVisibility'
					})
				],
				items: [{
					xtype: 'bcDateField',
					fieldLabel: SDSC.i18n.text.KEY26,
					bind: {
						value: '{newVisibleSince}'
					}
				}
				]
			}
		}
	],

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'sdscWidget',
			margin: '10 10 0 10',
			title: SDSC.i18n.text.KEY7,
			listeners: {
				refresh: 'onRefresh'
			},
			items: [
				{
					xtype: 'container',
					margin: '10 10 10 10',
					layout: {
						type: 'hbox',
						align: 'center'
					},

					items: [
						{
							xtype: 'sdscForumBreadcrumbs',
							bind: {
								forum: '{topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forum.name + '}',
								category: '{topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forumCategory.name + '}',
								topic: '{topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forumTopicName.name + '}'
							}
						},
						{
							xtype: 'box',
							flex: 1
						},
						{
							xtype: 'sdscSearchContainer',
							checkboxesFirst: true,
							width: 450,
							margin: '0 9 0 0',
							layout: {
								type: 'hbox'
							},
							bind: {
								searchParams: '{searchParams}'
							}
						},
						{
							xtype: 'bcToggleButton',
							iconCls: 'fa fa-star-o fa-size-24px fa-color-base',
							pressedCls: 'fa fa-star fa-size-24px fa-color-base',
							ui: 'toolbar',
							handler: 'onToggleFavourite',
							bind: {
								pressed: '{topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.favourite.name + '}'
							}
						},
						{
							xtype: 'bcToggleButton',
							iconCls: 'fa fa-envelope-o fa-size-24px fa-color-base',
							pressedCls: 'fa fa-envelope fa-size-24px fa-color-base',
							ui: 'toolbar',
							margin: '0 0 0 10',
							handler: 'onToggleNotification',
							bind: {
								pressed: '{topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.notified.name + '}'
							}
						},
						BC.component.Button.createButtonNew({
							text: '',
							tooltip: SDSC.i18n.text.KEY24,
							handler: 'onCreateArticleButtonClick',
							margin: '0 0 0 10',
							disabled: true,
							bind: {
								disabled: '{createButtonBehavior.disabled}'
							}
						}),
						{
							xtype: 'bcToggleButton',
							margin: '0 0 0 10',
							iconCls: 'fa fa-paperclip',
							pressedCls: 'fa fa-paperclip',
							tooltip: SDSC.i18n.text.KEY69 + '/' + SDSC.i18n.text.KEY66,
							handler: 'onTogglePin',
							hidden: true,
							disabled: true,
							bind: {
								pressed: '{topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.pinned.name + '}',
								disabled: '{pinToggleButtonBehavior.disabled}',
								visible: '{pinToggleButtonBehavior.visible}'
							}
						},
						{
							xtype: 'bcToggleButton',
							margin: '0 0 0 1',
							iconCls: 'fa fa-unlock',
							pressedCls: 'fa fa-lock',
							tooltip: SDSC.i18n.text.KEY22 + '/' + SDSC.i18n.text.KEY5,
							handler: 'onToggleActivity',
							hidden: true,
							disabled: true,
							bind: {
								pressed: '{!topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.active.name + '}',
								disabled: '{activityToggleButtonBehavior.disabled}',
								visible: '{activityToggleButtonBehavior.visible}'
							}
						},
						{
							xtype: 'bcToggleButton',
							margin: '0 0 0 1',
							iconCls: 'fa fa-eye',
							pressedCls: 'fa fa-eye-slash',
							tooltip: SDSC.i18n.text.KEY2 + '/' + SDSC.i18n.text.KEY13,
							handler: 'onToggleVisibility',
							hidden: true,
							disabled: true,
							bind: {
								pressed: '{!topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.visible.name + '}',
								disabled: '{visibilityToggleButtonBehavior.disabled}',
								visible: '{visibilityToggleButtonBehavior.visible}'
							}
						},
						{
							xtype: 'button',
							margin: '0 0 0 1',
							iconCls: 'fa fa-trash',
							tooltip: SDSC.i18n.text.KEY29,
							handler: 'onDelete',
							hidden: true,
							disabled: true,
							bind: {
								disabled: '{deleteButtonBehavior.disabled}',
								visible: '{deleteButtonBehavior.visible}'
							}
							// }, {
							// 	xtype: 'bcComboBox',
							// 	margin: '0 0 0 10'
						}
					]
				}
			]
		},
		{
			xtype: 'sdscArticleList',
			reference: 'articleGrid',
			margin: '0 10 10 10',
			border: true,
			flex: 1,
			scrollable: true,
			listeners: {
				quote: 'onQuote'
			},
			bind: {
				store: '{articleStore}',
				title: '{topicData.' + SDSC.modelGen.community.forum.ForumTopicViewOTOModel.metadata.forumTopicName.name + '}'
			}
		}
	]
});
