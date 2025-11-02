/**
 * TODO - add description
 *
 * @author jan.milota
 * @since 12.02.2016
 */
Ext.define('SDSC.component.main.MainToolbar', {
	extend: 'Ext.toolbar.Toolbar',
	alias: 'widget.sdscMainToolbar',

	requires: [
		'BC.EnumMetadata',
		'SDSC.i18n'
	],

	uses: [
		'SDSC.component.main.MainToolbarButton'
	],

	ui: 'seatMainToolbar',
	margin: '1 1 0 1',

	border: false,

	config: {
		userActionPermissions: undefined
	},
	bind: {
		userActionPermissions: '{userActionPermissions}'
	},


	/**
	 * @param {SDSC.session.UserActionPermissionsOTO} userActionPermissions
	 */
	updateUserActionPermissions: function (userActionPermissions) {

		if (!Ext.isObject(userActionPermissions)) {
			return;
		}

		Ext.suspendLayouts();

		var me = this,
			tbSeparator = me.getToolbarSeparator(),
			cPermissionLevel = BC.EnumMetadata.permissionLevel.constants;

		me.removeAll();

		// HOME

		me.add({
			xtype: 'sdscMainToolbarButton',
			text: SDSC.i18n.text.KEY25,
			handler: function () {
				me.lookupController().redirectTo('home', false);
			}
		}, tbSeparator);

		// MEMBERS

		if (userActionPermissions.viewMemberListPermissionLevel === cPermissionLevel.ENABLED.name) {
			me.add({
				xtype: 'sdscMainToolbarButton',
				text: SDSC.i18n.text.KEY40,
				handler: function () {
					me.lookupController().redirectTo('member', false);
				}
			}, tbSeparator);
		}

		if (userActionPermissions.viewMemberListPermissionLevel === cPermissionLevel.ENABLED.name) {
			me.add({
				xtype: 'sdscMainToolbarButton',
				text: SDSC.i18n.text.KEY37,
				handler: function () {
					me.lookupController().redirectTo('members', false);
				}
			}, tbSeparator);
		}

		// FORUM

		if (userActionPermissions.viewForumListPermissionLevel === cPermissionLevel.ENABLED.name) {
			me.add({
				xtype: 'sdscMainToolbarButton',
				text: SDSC.i18n.text.KEY7,
				handler: function () {
					me.lookupController().redirectTo('forum', false);
				}
			}, tbSeparator);
		}

		if (userActionPermissions.generateProfitTaxationSalesmanReportPermissionLevel === cPermissionLevel.ENABLED.name) {
			me.add({
				xtype: 'sdscMainToolbarButton',
				text: SDSC.i18n.text.KEY221,
				handler: 'onProfitTaxationSalesmanButtonClick'
			}, tbSeparator);
		}

		// ADMIN
		var adminMenu = [];
		if (userActionPermissions.generateForumTopicArticleReportPermissionLevel === cPermissionLevel.ENABLED.name) {
			adminMenu.push(
				{
					text: SDSC.i18n.text.KEY102,
					handler: 'onDailyReportButtonClick'
				}
			);
		}
		if (userActionPermissions.generateProfitTaxationAdminReportPermissionLevel === cPermissionLevel.ENABLED.name) {
			adminMenu.push({
				text: SDSC.i18n.text.KEY221,
				handler: 'onProfitTaxationAdminButtonClick'
			}, tbSeparator);
		}
		if (userActionPermissions.viewCustomWidgetConfigurationPermissionLevel === cPermissionLevel.ENABLED.name) {
			adminMenu.push(
				{
					text: SDSC.i18n.text.KEY96,
					handler: function () {
						me.lookupController().redirectTo('custom_widget_configuration', false)
					}
				}
			);
		}
		if (userActionPermissions.viewQuartzJobListPermissionLevel === cPermissionLevel.ENABLED.name) {
			adminMenu.push(
				{
					text: SDSC.i18n.text.KEY219,
					handler: function () {
						me.lookupController().redirectTo('quartzJobs', false)
					}
				}
			);
		}

		if (adminMenu.length > 0) {
			me.add({
				xtype: 'sdscMainToolbarButton',
				text: SDSC.i18n.text.KEY98,
				arrowVisible: false,
				menu: {
					plain: true,
					items: adminMenu
				}
			}, tbSeparator);
		}

		Ext.resumeLayouts();
	},

	/**
	 * @protected
	 * @returns {{xtype: string, autoEl: string, cls: string, height: number, width: number}}
	 */
	getToolbarSeparator: function () {
		return {
			xtype: 'box',
			autoEl: 'div',
			cls: 'seat-tb-white-separator',
			height: '100%',
			width: 1
		};
	}
});
