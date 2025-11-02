/**
 * Home view.
 *
 * @author jan.milota
 * @since 26.09.2016
 */
Ext.define('SDSC.view.community.home.Home', {
	extend: 'Ext.panel.Panel',
	alias: 'widget.sdscHome',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.component.common.Widget',
		'SDSC.component.community.activity.ActivityListWidget',
		'SDSC.component.community.member.MemberTableWidget',
		'SDSC.component.community.search.SearchContainer',
		'SDSC.i18n',
		'SDSC.view.community.home.HomeController',
		'SDSC.view.community.home.HomeViewModel'
	],

	controller: 'sdscHomeController',
	viewModel: { type: 'sdscHomeViewModel' },

	isTab: true,  // to be selected by query to identify container where  dialogs will be places (to be centered here, used by e.g. ImageUploadPlugin)

	listeners: {
		activate: 'onRefresh'
	},

	padding: 10,

	layout: {
		type: 'hbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'sdscMemberTableWidget',
			scrollable: true,
			title: SDSC.i18n.text.KEY8,
			flex: 1,
			imageSize: 80,
			listeners: {
				refresh: 'onLoggedInMemberListRefresh'
			},
			bind: {
				store: '{loggedInMemberStore}'
			}
		},
		{
			xtype: 'sdscActivityListWidget',
			title: SDSC.i18n.text.KEY10,
			flex: 2,
			margin: '0 0 0 10',
			listeners: {
				refresh: 'onActivityRefresh'
			},
			bind: {
				store: '{activityStore}'
			}
		},
		{
			xtype: 'container',
			flex: 1,
			margin: '0 0 0 10',
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'sdscWidget',
					title: SDSC.i18n.text.KEY31,
					bodyPadding: 15,
					items: [{
						xtype: 'sdscSearchContainer',
						bind: {
							searchParams: '{searchParams}'
						}
					}
					]
				},
				{
					xtype: 'sdscMemberTableWidget',
					scrollable: true,
					title: SDSC.i18n.text.KEY16,
					flex: 2,
					margin: '10 0 0 0',
					imageSize: 80,
					listeners: {
						refresh: 'onNewMemberListRefresh'
					},
					bind: {
						store: '{newMemberStore}'
					}
				}
				// 	xtype: 'sdscWidget',
				// 	title: SDSC.i18n.text.KEY4,
				// 	flex: 1,
				// 	margin: '10 0 0 0'
			]
		}
	]
});
