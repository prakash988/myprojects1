/**
 * Member list view.
 *
 * @author jan.milota
 * @since 22.11.2016
 */
Ext.define('SDSC.view.community.member.MemberList', {
	extend: 'Ext.Container',
	alias: 'widget.sdscMemberList',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'SDSC.component.common.Widget',
		'SDSC.component.community.activity.ActivityListWidget',
		'SDSC.component.community.member.MemberTableWidget',
		'SDSC.component.community.search.SearchContainer',
		'SDSC.i18n',
		'SDSC.view.community.member.MemberListController',
		'SDSC.view.community.member.MemberListViewModel'
	],

	controller: 'sdscMemberListController',
	viewModel: {
		type: 'sdscMemberListViewModel'
	},

	isTab: true,  // to be selected by query to identify container where  dialogs will be places (to be centered here, used by e.g. ImageUploadPlugin)

	listeners: {
		activate: 'onRefresh'
	},

	padding: 10,

	layout: {
		type: 'hbox',
		align: 'stretch'
	},

	items: [{
		xtype: 'sdscMemberTableWidget',
		flex: 3,
		scrollable: true,
		title: SDSC.i18n.text.KEY37,
		hidden: true,
		listeners: {
			refresh: 'onMemberListRefresh'
		},
		bind: {
			title: '{memberTableTitle}',
			store: '{memberStore}',
			hidden: '{memberTableWidgetHidden}'
		}
	}, {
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
				hidden: true,
				bind: {
					hidden: '{memberSearchHidden}'
				},
				items: [{
					xtype: 'sdscSearchContainer',
					bind: {
						searchParams: '{searchParams}'
					}
				}]
			}, {
				xtype: 'sdscActivityListWidget',
				flex: 1,
				margin: '10 0 0 0',
				title: SDSC.i18n.text.KEY41,
				hidden: true,
				listeners: {
					refresh: 'onActivityRefresh'
				},
				bind: {
					store: '{activityStore}',
					hidden: '{memberActivityListHidden}'
				}
			}]
	}]
});
