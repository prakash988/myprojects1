/**
 * Protocol Benefit OTO Model
 *
 * @author petr.darbujan
 * @since 05.01.2023
 */
Ext.define('PSAFS.model.protocol.base.ProtocolBenefitOTOModel', {
    extend: 'PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel',

    requires: [
        'Ext.data.identifier.Negative',
        'PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel'
    ],

    statics: {
        metadata: PSAFS.modelGen.protocol.base.ProtocolBenefitOTOModel.metadata
    },

    identifier: 'negative' // to generate -1, -2 etc on the client
});