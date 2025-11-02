/**
 *
 * @author adam.dressler
 * @since 13.12.2018
 */
Ext.define('SDSC.community.widgets.forum.ForumTopicDetailWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscForumTopicDetailWidget',

	requires: [
		'BC.Button',
		'BC.component.DialogWindow',
		'BC.field.Datefield',
		'BC.form.FormPanel',
		'Ext.layout.Float',
		'Ext.menu.Menu',
		'SDSC.component.CircleIconButton',
		'SDSC.component.article.ArticleListPanel',
		'SDSC.i18n',
		'SDSC.view.community.common.ArticleDialog'
	],

	cls: 'border-panel widget-panel bread-scrums-panel',

	controller: 'sdscForumTopicDetailWidgetController',
	viewModel: { type: 'sdscForumTopicDetailWidgetViewModel' },

	listeners: {
		onWidgetInit: 'onWidgetInit'
	},

	widgetType: SDSC.EnumMetadata.view.WidgetType.constants.FORUM_TOPIC_DETAIL.name,

	padding: '0 0 18 0',

	dialog: {
		xtype: 'bcDialogWindow',

		closable: false,
		maximizable: false,
		width: 500,
		title: SDSC.i18n.text.KEY3,
		items: [
			{
				xtype: 'bcFormPanel',
				buttons: [
					BC.Button.createButtonSave({
						disabled: true,
						height: 34,
						bind: {
							disabled: '{!newVisibleSince}'
						},
						handler: 'onEnableVisibility',
						ui: 'action round',
						margin: '0 10 5 0'
					}),
					BC.Button.createButtonCancel({
						height: 34,
						handler: 'onCancelEnableVisibility',
						ui: 'round action grey',
						margin: '0 0 5 0'
					})
				],
				items: [{
					xtype: 'bcDateField',
					label: SDSC.i18n.text.KEY26,
					labelAlign: 'left',
					bind: {
						value: '{newVisibleSince}'
					}
				}]
			}
		]
	},

	getArticleDialog: function () {
		return Ext.create({
			xtype: 'sdscArticleDialog'
		})
	},

	items: [
		{
			xtype: 'container',
			padding: '0 0 0 18',
			layout: 'float',
			cls: 'bread-scrums-container',
			items: [
				{
					xtype: 'container',
					layout: 'float',
					items: [
						{
							bind: {
								html: '<p class="bread-scrums" style="padding-left: 5px; padding-right: 5px" ">' + '{forumsLink}' + '</p>',
								hidden: '{!forumsLink}'
							}
						},
						{
							html: '<p class="bread-scrums"><i class="x-fal fa-angle-right"></i></span></p>'
						},
						{
							bind: {
								html: '<p class="bread-scrums" style="padding-left: 5px; padding-right: 5px">' + '{forumLink}' + '</p>',
								hidden: '{!forumLink}'
							}
						},
						{
							html: '<p class="bread-scrums"><span style="padding: 0 5px 0 0"><i class="x-fal fa-angle-right"></i></span></p>'
						},
						{
							bind: {
								html: '<p class="bread-scrums" >' + '{forumCategoryLink}' + '</p>',
								hidden: '{!forumCategoryLink}'
							}
						},
						{
							html: '<p class="bread-scrums" style="padding-left: 5px; padding-right: 5px"><span><i class="x-fal fa-angle-right"></i></span></p>'
						},
						{
							bind: {
								html: '<p class="bread-scrums" >' + '{topicData.forumTopicName}' + '</p>',
								hidden: '{!topicData.forumTopicName}'
							}
						}
					]
				},
				{
					flex: 1
				},
				{
					xtype: 'container',
					cls: 'float-right-container',
					margin: '10 0 0 0',
					items: [
						{
							xtype: 'button',
							iconCls: 'far fa-bars',
							cls: 'icon-top-alignment',
							hidden: true,
							hasMenuCls: '',
							bind: {
								hidden: '{showVerticalMenu}'
							},
							menu: {
								xtype: 'menu',
								hidden: true,
								floated: true,
								bind: {
									hidden: '{showVerticalMenu}'
								},
								items: [
									{
										xtype: 'sdscCircleIconButton',
										handler: 'onToggleFavourite',
										hidden: true,
										defaultIconCls: 'x-fal fa-heart',
										pressedIconCls: 'x-fas fa-heart',
										bind: {
											iconCls: '{topicData.favourite ? "x-fas fa-heart" : "x-fal fa-heart"}',
											hidden: '{showVerticalMenu}'
										}
									},
									{
										xtype: 'sdscCircleIconButton',
										handler: 'onToggleNotification',
										hidden: true,
										bind: {
											iconCls: 'base-font-size seat-orange-color {topicData.notified ? "x-fas fa-envelope" : "x-fal fa-envelope"}',
											hidden: '{showVerticalMenu}'
										}
									},
									{
										xtype: 'sdscCircleIconButton',
										tooltip: SDSC.i18n.text.KEY24,
										handler: 'onCreateArticleButtonClick',
										iconCls: 'base-font-size seat-orange-color fas fa-plus-square',
										hidden: true,
										disabled: true,
										bind: {
											hidden: '{showVerticalMenu}',
											disabled: '{createButtonBehavior.disabled}'
										}
									},
									{
										xtype: 'sdscCircleIconButton',
										defaultTooltip: SDSC.i18n.text.KEY69,
										pressedTooltip: SDSC.i18n.text.KEY66,
										handler: 'onTogglePin',
										hidden: true,
										disabled: true,
										bind: {
											disabled: '{pinToggleButtonBehavior.disabled}',
											hidden: '{!pinToggleButtonBehavior.visible || showVerticalMenu}',
											iconCls: 'base-font-size seat-orange-color {topicData.pinned ? "x-fas fa-thumbtack" : "x-fal fa-thumbtack"}'
										}
									},
									{
										xtype: 'sdscCircleIconButton',
										defaultTooltip: SDSC.i18n.text.KEY22,
										pressedTooltip: SDSC.i18n.text.KEY5,
										handler: 'onToggleActivity',
										hidden: true,
										disabled: true,
										bind: {
											disabled: '{activityToggleButtonBehavior.disabled}',
											iconCls: 'base-font-size seat-orange-color {topicData.active ? "x-fal fa-lock" : "x-fas fa-lock"}'
										}
									},
									{
										xtype: 'sdscCircleIconButton',
										defaultTooltip: SDSC.i18n.text.KEY2,
										pressedTooltip: SDSC.i18n.text.KEY13,
										handler: 'onToggleVisibility',
										hidden: true,
										disabled: true,
										bind: {
											iconCls: 'base-font-size seat-orange-color {topicData.visible ? "x-fas fa-eye" : "x-fal fa-eye"}',
											disabled: '{visibilityToggleButtonBehavior.disabled}',
											hidden: '{!visibilityToggleButtonBehavior.visible || layoutIdent!==2}'
										}
									},
									{
										xtype: 'sdscCircleIconButton',
										iconCls: 'base-font-size seat-orange-color fal fa-trash',
										hidden: true,
										disabled: true,
										handler: 'onDelete',
										bind: {
											disabled: '{deleteButtonBehavior.disabled}',
											hidden: '{!deleteButtonBehavior.visible || layoutIdent!==2}'
										}
									}
								]
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onToggleFavourite',
							hidden: true,
							pressedIconCls: 'x-fas fa-heart',
							defaultIconCls: 'x-fal fa-heart',
							bind: {
								pressed: '{topicData.favourite}',
								hidden: '{layoutIdent === 2}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							handler: 'onToggleNotification',
							pressedIconCls: 'x-fas fa-envelope',
							defaultIconCls: 'x-fal fa-envelope',
							hidden: true,
							bind: {
								hidden: '{layoutIdent === 2}',
								pressed: '{topicData.notified}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							tooltip: SDSC.i18n.text.KEY24,
							handler: 'onCreateArticleButtonClick',
							iconCls: 'fas fa-plus-square',
							alwaysPressed: true,
							pressed: true,
							hidden: true,
							bind: {
								hidden: '{layoutIdent === 2}',
								disabled: '{createButtonBehavior.disabled}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							defaultTooltip: SDSC.i18n.text.KEY69,
							pressedTooltip: SDSC.i18n.text.KEY66,
							handler: 'onTogglePin',
							pressedIconCls: 'x-fas fa-thumbtack',
							defaultIconCls: 'x-fal fa-thumbtack',
							hidden: true,
							disabled: true,
							bind: {
								disabled: '{pinToggleButtonBehavior.disabled}',
								hidden: '{!pinToggleButtonBehavior.visible || layoutIdent === 2}',
								pressed: '{topicData.pinned}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							defaultTooltip: SDSC.i18n.text.KEY22,
							pressedTooltip: SDSC.i18n.text.KEY5,
							handler: 'onToggleActivity',
							pressedIconCls: 'x-fas fa-lock',
							defaultIconCls: 'x-fal fa-lock',
							hidden: true,
							disabled: true,
							bind: {
								disabled: '{activityToggleButtonBehavior.disabled}',
								hidden: '{!activityToggleButtonBehavior.visible || layoutIdent === 2}',
								pressed: '{topicData.active}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							defaultTooltip: SDSC.i18n.text.KEY2,
							pressedTooltip: SDSC.i18n.text.KEY13,
							handler: 'onToggleVisibility',
							pressedIconCls: 'x-fal fa-eye',
							defaultIconCls: 'x-fas fa-eye',
							hidden: true,
							bind: {
								pressed: '{topicData.visible}',
								disabled: '{visibilityToggleButtonBehavior.disabled}',
								hidden: '{!visibilityToggleButtonBehavior.visible || layoutIdent === 2}'
							}
						},
						{
							xtype: 'sdscCircleIconButton',
							iconCls: 'fal fa-trash',
							alwaysPressed: true,
							hidden: true,
							handler: 'onDelete',
							bind: {
								disabled: '{deleteButtonBehavior.disabled}',
								hidden: '{!deleteButtonBehavior.visible || layoutIdent === 2}'
							}
						}
					]
				}
			]
		},
		{
			xtype: 'component',
			cls: 'section-separator'
		},
		{
			xtype: 'sdscArticleListPanel',
			bind: {
				store: '{articleStore}',
				articleRecordPosition: '{articleRecordPosition}'
			},
			listeners: {
				articleReplyPrepared: 'onArticleReply'
			}
		}
	]
});
