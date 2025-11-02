/**
 * ActivityList Widget Controller
 *
 * @author petr.darbujan
 * @since 23.04.2019
 */
Ext.define('SDSC.community.widgets.activity.ActivityListWidgetController', {
    extend: 'Ext.app.ViewController',
    alias: 'controller.sdscActivityListWidgetController',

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