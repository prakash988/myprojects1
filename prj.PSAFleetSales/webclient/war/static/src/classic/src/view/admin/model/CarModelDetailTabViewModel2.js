/**
 * TODO - add description
 *
 * @author User
 * @since 30-08-2019
 */
Ext.define('PSAFS.view.admin.model.CarModelDetailTabViewModel2', {
    extend: 'Ext.app.ViewModel',
    alias: 'viewmodel.psafsCarModelDetailTabViewModel2',

    mixins: ['BC.data.mixin.TContextModelMixin'],

    requires: [
        'BC.i18n',
        'BC.utils.BehaviorUtils',
        'PSAFS.modelGen.admin.CarModelDetailOTOModel'
    ],

    uses: [
        'PSAFS.i18n'
    ],

    data: {
        carModelDetail: null,
        tabMode: BC.utils.BehaviorUtils.modes.view,
        carModelId: null
    },

    formulas: {
        carModelModificationBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelModificationPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),
        carModelDeletionBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelDeletionPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),
        testModelDefinitionBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.affectedLcdvCodesReportGenerationPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),
        carModelCopyBtnMB: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
            PSAFS.modelGen.admin.CarModelDetailOTOModel.metadata.carModelCopyingPermissionLevel.name,
            null,
            BC.utils.BehaviorUtils.behaviors.HIDDEN,
            BC.utils.BehaviorUtils.behaviors.HIDDEN
        ),
        tabTitle: {
            bind: '{tabMode}',
            get: function (mode) {
                return mode === BC.utils.BehaviorUtils.modes.create ? PSAFS.i18n.text.admin.model.detail.title.MODEL + '-' + BC.i18n.text.common.btn.neu.LABEL :
                    PSAFS.i18n.text.admin.model.detail.title.MODEL
            }
        }
    }
});