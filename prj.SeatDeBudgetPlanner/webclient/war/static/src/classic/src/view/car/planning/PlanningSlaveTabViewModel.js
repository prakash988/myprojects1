/**
 * Planung Slave Tab View Model
 *
 * @author bretislav.kindl
 * @since 27.09.2021
 */
Ext.define('SDBP.view.car.planning.PlanningSlaveTabViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdbpPlanningSlaveTabModel',

    mixins: ['BC.data.mixin.TContextModelMixin'],

    stores: {},

    data: {
        /** @type {SDBP.car.CarPlanningDataOTO} */
        planningData: null,
        changeTimestamp: null
    }
});