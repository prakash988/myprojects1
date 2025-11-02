/**
 *
 * @author adam.dressler
 * @since 03.12.2018
 */
Ext.define('SDSC.community.widgets.member.MemberActivityListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscMemberActivityListWidgetController',

	onWidgetInit: function(){
	var store = this.getView().getWidgetStore(),
		viewParams = this.getView().getViewParams() || {};

	// store.setListeners(this.getView().getStoreListeners());
	//
	// if (viewParams) {
	// 	viewParams = { params: viewParams }
	// }
	//
	// if (store){
	// 	store.reload(viewParams);
	// }
}
});