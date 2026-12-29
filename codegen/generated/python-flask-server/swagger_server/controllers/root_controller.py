import connexion
import six

from swagger_server import util


def info(x_api_version=None, accept_language=None):  # noqa: E501
    """Informations sur l&#x27;application et le commit déployé

     # noqa: E501

    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: Dict[str, str]
    """
    return 'do some magic!'


def info1(x_api_version=None, accept_language=None):  # noqa: E501
    """Informations sur l&#x27;application et le commit déployé

     # noqa: E501

    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: Dict[str, str]
    """
    return 'do some magic!'


def root(x_api_version=None, accept_language=None):  # noqa: E501
    """Point d&#x27;entrée de l&#x27;API

    En v2, renvoie les liens vers toutes les ressources (HATEOAS). # noqa: E501

    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: Dict[str, object]
    """
    return 'do some magic!'


def root1(x_api_version=None, accept_language=None):  # noqa: E501
    """Point d&#x27;entrée de l&#x27;API

    En v2, renvoie les liens vers toutes les ressources (HATEOAS). # noqa: E501

    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: Dict[str, object]
    """
    return 'do some magic!'
