import connexion
import six

from swagger_server.models.api_error import ApiError  # noqa: E501
from swagger_server.models.evaluation_create_request import EvaluationCreateRequest  # noqa: E501
from swagger_server.models.evaluation_response import EvaluationResponse  # noqa: E501
from swagger_server import util


def create4(body, x_api_version=None, accept_language=None):  # noqa: E501
    """Créer une évaluation

    author, model, metric et value sont obligatoires. value entre 0 et 1 pour accuracy, f1, auc ; &gt;&#x3D; 0 pour rmse, mae. # noqa: E501

    :param body: 
    :type body: dict | bytes
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: EvaluationResponse
    """
    if connexion.request.is_json:
        body = EvaluationCreateRequest.from_dict(connexion.request.get_json())  # noqa: E501
    return 'do some magic!'


def create5(body, x_api_version=None, accept_language=None):  # noqa: E501
    """Créer une évaluation

    author, model, metric et value sont obligatoires. value entre 0 et 1 pour accuracy, f1, auc ; &gt;&#x3D; 0 pour rmse, mae. # noqa: E501

    :param body: 
    :type body: dict | bytes
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: EvaluationResponse
    """
    if connexion.request.is_json:
        body = EvaluationCreateRequest.from_dict(connexion.request.get_json())  # noqa: E501
    return 'do some magic!'


def delete4(id, x_api_version=None, accept_language=None):  # noqa: E501
    """Supprimer une évaluation

    Renvoie {\&quot;id\&quot;: ...}. # noqa: E501

    :param id: 
    :type id: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def delete5(id, x_api_version=None, accept_language=None):  # noqa: E501
    """Supprimer une évaluation

    Renvoie {\&quot;id\&quot;: ...}. # noqa: E501

    :param id: 
    :type id: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def get4(id, x_api_version=None, accept_language=None):  # noqa: E501
    """Consulter une évaluation

     # noqa: E501

    :param id: 
    :type id: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def get5(id, x_api_version=None, accept_language=None):  # noqa: E501
    """Consulter une évaluation

     # noqa: E501

    :param id: 
    :type id: int
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def list4(page=None, limit=None, offset=None, sort=None, metric=None, min_value=None, max_value=None, dataset_name=None, x_api_version=None, accept_language=None):  # noqa: E501
    """Lister / filtrer les évaluations

    Liste paginée. Pagination : page+limit ou offset+limit (v2). Formats : JSON, CSV, XML (en-tête Accept avec coefficients q). Réponse v2 avec liens HATEOAS et en-tête Link. Tri par défaut : date décroissante. # noqa: E501

    :param page: Numéro de page (à partir de 0). Exclusif avec offset.
    :type page: int
    :param limit: Taille de page, entre 1 et 100 (défaut 10).
    :type limit: int
    :param offset: Décalage (multiple de limit). Exclusif avec page. v2 uniquement.
    :type offset: int
    :param sort: Tri : champ,asc|desc (répétable, ex. sort&#x3D;name,asc&amp;sort&#x3D;downloads,desc). v2 uniquement. Champs : metric, value, datasetName, publishDate
    :type sort: List[str]
    :param metric: Filtre par métrique : accuracy, f1, auc, rmse, mae (v2)
    :type metric: str
    :param min_value: Valeur minimum (v2)
    :type min_value: float
    :param max_value: Valeur maximum (v2)
    :type max_value: float
    :param dataset_name: Recherche dans le nom du jeu de données (v2)
    :type dataset_name: str
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'


def list5(page=None, limit=None, offset=None, sort=None, metric=None, min_value=None, max_value=None, dataset_name=None, x_api_version=None, accept_language=None):  # noqa: E501
    """Lister / filtrer les évaluations

    Liste paginée. Pagination : page+limit ou offset+limit (v2). Formats : JSON, CSV, XML (en-tête Accept avec coefficients q). Réponse v2 avec liens HATEOAS et en-tête Link. Tri par défaut : date décroissante. # noqa: E501

    :param page: Numéro de page (à partir de 0). Exclusif avec offset.
    :type page: int
    :param limit: Taille de page, entre 1 et 100 (défaut 10).
    :type limit: int
    :param offset: Décalage (multiple de limit). Exclusif avec page. v2 uniquement.
    :type offset: int
    :param sort: Tri : champ,asc|desc (répétable, ex. sort&#x3D;name,asc&amp;sort&#x3D;downloads,desc). v2 uniquement. Champs : metric, value, datasetName, publishDate
    :type sort: List[str]
    :param metric: Filtre par métrique : accuracy, f1, auc, rmse, mae (v2)
    :type metric: str
    :param min_value: Valeur minimum (v2)
    :type min_value: float
    :param max_value: Valeur maximum (v2)
    :type max_value: float
    :param dataset_name: Recherche dans le nom du jeu de données (v2)
    :type dataset_name: str
    :param x_api_version: Version de l&#x27;API (1 ou 2) quand elle n&#x27;est pas dans l&#x27;URI. Défaut : 2
    :type x_api_version: str
    :param accept_language: Langue des messages et des dates : fr ou en (ou paramètre ?lang&#x3D;)
    :type accept_language: str

    :rtype: None
    """
    return 'do some magic!'
