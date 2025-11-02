/**
 * Category view.
 *
 * @author jan.milota
 * @since 18.10.2016
 */
Ext.define('SDSC.view.community.forum.Category', {
	extend: 'Ext.Container',
	alias: 'widget.sdscCategory',

	requires: [
		'BC.component.Button',
		'BC.component.FormDialogWindow',
		'BC.component.ToggleButton',
		'BC.component.form.TextField',
		'BCCKE.HtmlEditor',
		'Ext.button.Button',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'SDSC.component.common.Widget',
		'SDSC.component.community.forum.ForumBreadcrumbs',
		'SDSC.component.community.forum.TopicGrid',
		'SDSC.component.community.search.SearchContainer',
		'SDSC.i18n',
		'SDSC.modelGen.community.forum.ForumCategoryViewOTOModel',
		'SDSC.plugin.ImageUploadPlugin',
		'SDSC.view.community.forum.CategoryController',
		'SDSC.view.community.forum.CategoryViewModel'
	],

	controller: 'sdscCategoryController',
	viewModel: { type: 'sdscCategoryViewModel' },

	isTab: true,  // to be selected by query to identify container where  dialogs will be places (to be centered here, used by e.g. ImageUploadPlugin)

	listeners: {
		activate: 'onRefresh'
	},

	layout: 'fit',

	lazyItems: [
		{
			xtype: 'bcFormDialogWindow',
			lazyConfigName: 'topicDialog',
			modal: true,
			title: SDSC.i18n.text.KEY1,
			layout: 'fit',
			width: '70%',
			height: 510,
			form: {
				buttons: [
					'->',
					BC.component.Button.createButtonSave({
						handler: 'onCreateTopic',
						formBind: true
					}),
					BC.component.Button.createButtonCancel({
						handler: 'onCreateTopicCancel'
					})
				],
				items: [{
					xtype: 'bcTextField',
					fieldLabel: SDSC.i18n.text.KEY33,
					labelWidth: 120,
					allowBlank: false,
					bind: {
						value: '{newTopicName}'
					}
				}, {
					xtype: 'bcckeHtmlEditor',
					editing: true,
					plugins: {
						ptype: 'sdscImageUploadPlugin',
						parentSelector: 'sdscCategory'
					},
					listeners: {
						beforeCropDialogShow: 'onBeforeImageCropDialogShow',
						cropDialogHide: 'onImageCropDialogHide'
					},
					bind: {
						value: '{newTopicArticleText}',
						editing: '{articleTextEditing}'
					}
				}]
			}
		}
	],

	items: [
		{
			xtype: 'sdscWidget',
			title: SDSC.i18n.text.KEY7,
			margin: '10 15 10 10',
			listeners: {
				refresh: 'onRefresh'
			},
			layout: {
				type: 'vbox',
				align: 'stretch'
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
								forum: '{categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forum.name + '}',
								category: '{categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumCategoryName.name + '}'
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
						BC.component.Button.createButtonNew({
							text: '',
							tooltip: SDSC.i18n.text.KEY1,
							handler: 'onCreateTopicButtonClick',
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
								pressed: '{categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.pinned.name + '}',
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
								pressed: '{!categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.active.name + '}',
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
								pressed: '{!categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.visible.name + '}',
								disabled: '{activityToggleButtonBehavior.disabled}',
								visible: '{activityToggleButtonBehavior.visible}'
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
				},
				{
					xtype: 'sdscTopicGrid',
					flex: 1,
					listeners: {
						itemdblclick: 'onItemDoubleClick',
						favouriteToggle: 'onToggleTopicFavourite',
						notificationToggle: 'onToggleTopicNotification'
					},
					bind: {
						title: '{categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumCategoryName.name + '}',
						topicData: '{categoryData.' + SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumTopicList.name + '}'
					}
				}
			]
		}
	]
});
