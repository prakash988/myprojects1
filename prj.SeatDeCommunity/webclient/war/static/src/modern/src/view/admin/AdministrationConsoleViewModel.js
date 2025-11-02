/**
 * Administration console view model
 *
 * @author priyanka.khatawate
 * @since 05.06.2019
 */
Ext.define('SDSC.view.admin.AdministrationConsoleViewModel', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.sdscAdministrationConsoleViewModel',

    requires: [
        'BC.utils.BehaviorUtils',
        'SDSC.modelGen.admin.AdministrationConsoleOTOModel'
    ],

    mixins: ['BC.data.mixin.TContextModelMixin'],

    formulas: {
        administrationConsoleActionsPerformBehavior: BC.utils.BehaviorUtils.createBehaviorPermissionFormula(SDSC.modelGen.admin.AdministrationConsoleOTOModel.metadata.administrationConsoleActionsPerformPermissionLevel.name, 'administrationConsoleRecord')
    },

    data: {
        administrationConsoleRecord: undefined,
        serverInfo:undefined
    }
})
;