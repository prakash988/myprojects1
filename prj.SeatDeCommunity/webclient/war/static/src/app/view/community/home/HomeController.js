/**
 * Home controller.
 *
 * @author jan.milota
 * @since 29.09.2016
 */
Ext.define('SDSC.view.community.home.HomeController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscHomeController',

	onRefresh: function () {

		var v = this.getView();

		if (!v.rendered) {
			v.on({ afterlayout: this.onRefresh, scope: this, single: true });
			return;
		}

		this.getViewModel().notify();

		this.onLoggedInMemberListRefresh();
		this.onNewMemberListRefresh();
		this.onActivityRefresh();
	},

	onLoggedInMemberListRefresh: function () {
		this.getStore('loggedInMemberStore').reload();
	},

	onNewMemberListRefresh: function () {
		this.getStore('newMemberStore').reload();
	},

	onActivityRefresh: function () {
		this.getStore('activityStore').reload();
	}
});